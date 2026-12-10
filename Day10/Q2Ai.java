import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

public class Q2Ai {
  public static void main(String[] args) {
    try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
      String line;
      long res = 1L;
      for (int block = 0; block < 5; block++) {
        List<char[]> map = new ArrayList<>();
        while ((line = br.readLine()) != null && !line.isEmpty()) {
          char[] cur = line.toCharArray();
          map.add(cur);
        }
        char[][] grid = map.toArray(new char[0][]);
        int x = grid.length, y = grid[0].length;
        char[][] cur = new char[x][y];
        shelter = new char[x][y];
        for (int i = 0; i < x; i++) {
          for (int j = 0; j < y; j++) {
            if (grid[i][j] == '@') {
              cur[i][j] = '@';
              shelter[i][j] = '.';
            } else if (grid[i][j] == 'S') {
              cur[i][j] = '.';
              shelter[i][j] = '@';
            } else {
              cur[i][j] = '.';
              shelter[i][j] = '.';
            }
          }
        }
        res *= astar(cur, grid);
      }
      System.out.println(res);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  private static char[][] shelter;

  private static String charToString(char[][] cur) {
    StringBuilder sb = new StringBuilder();
    for (char[] row : cur) {
      sb.append(row);
    }
    return sb.toString();
  }

  private static char[][] move(char[][] cur, int dir, char[][] grid) {
    int[][] dirs = new int[][] {
        { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 }
    };
    int x = cur.length, y = cur[0].length;
    int di = dirs[dir][0];
    int dj = dirs[dir][1];

    // 深拷贝，避免影响原来的状态
    char[][] next = new char[x][y];
    for (int i = 0; i < x; i++) {
      next[i] = cur[i].clone();
    }

    for (int a = 0; a < x; a++) {
      for (int b = 0; b < y; b++) {

        int i = di == 1 ? x - 1 - a : a;
        int j = dj == 1 ? y - 1 - b : b;

        if (next[i][j] != '@')
          continue;

        int ni = i + di;
        int nj = j + dj;

        // 判断边界
        if (ni < 0 || nj < 0 || ni >= x || nj >= y)
          continue;

        // 判断障碍物
        if (grid[ni][nj] == '#')
          continue;

        // 判断是否有其他车辆
        if (next[ni][nj] == '@')
          continue;

        // 移动车辆
        next[ni][nj] = '@';
        next[i][j] = '.';
      }
    }

    return next;
  }

  private static int[][] getDistances(char[][] grid) {
    int x = grid.length, y = grid[0].length;

    int[][] dist = new int[x][y];
    Queue<int[]> queue = new ArrayDeque<>();

    for (int i = 0; i < x; i++) {
      Arrays.fill(dist[i], -1);

      for (int j = 0; j < y; j++) {
        if (grid[i][j] == 'S') {
          dist[i][j] = 0;
          queue.offer(new int[] { i, j });
        }
      }
    }

    int[][] dirs = {
        { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 }
    };

    while (!queue.isEmpty()) {
      int[] cur = queue.poll();

      for (int[] dir : dirs) {
        int ni = cur[0] + dir[0];
        int nj = cur[1] + dir[1];

        if (ni < 0 || nj < 0 || ni >= x || nj >= y)
          continue;

        if (grid[ni][nj] == '#' || dist[ni][nj] != -1)
          continue;

        dist[ni][nj] = dist[cur[0]][cur[1]] + 1;
        queue.offer(new int[] { ni, nj });
      }
    }

    return dist;
  }

  private static int heuristic(char[][] cur, int[][] dist) {
    int max = 0;

    for (int i = 0; i < cur.length; i++) {
      for (int j = 0; j < cur[0].length; j++) {
        if (cur[i][j] == '@') {
          if (dist[i][j] == -1)
            return -1;

          max = Math.max(max, dist[i][j]);
        }
      }
    }

    return max;
  }

  private record State(
      char[][] cars,
      String key,
      int g,
      int h) {
    public int f() {
      return g + h;
    }
  }

  private static int astar(char[][] cur, char[][] grid) {

    int[][] dist = getDistances(grid);

    PriorityQueue<State> queue = new PriorityQueue<>(
        Comparator.comparingInt(State::f)
            .thenComparingInt(State::h));

    HashMap<String, Integer> visited = new HashMap<>();

    String startKey = charToString(cur);
    int startH = heuristic(cur, dist);

    if (startH == -1)
      return -1;

    queue.offer(new State(cur, startKey, 0, startH));
    visited.put(startKey, 0);

    long count = 0;

    while (!queue.isEmpty()) {
      State now = queue.poll();

      // 跳过已经被更短路径替代的状态
      if (now.g() > visited.get(now.key()))
        continue;

      if (Arrays.deepEquals(now.cars(), shelter)) {
        return now.g();
      }

      for (int dir = 0; dir < 4; dir++) {
        char[][] next = move(now.cars(), dir, grid);

        String key = charToString(next);
        int g = now.g() + 1;

        // 已经存在更短或相同长度的路径
        if (g >= visited.getOrDefault(
            key, Integer.MAX_VALUE))
          continue;

        int h = heuristic(next, dist);

        if (h == -1)
          continue;

        visited.put(key, g);
        queue.offer(new State(next, key, g, h));
      }

      // 性能监控
      if (++count % 10000 == 0) {
        System.out.println(
            "G: " + now.g()
                + ", H: " + now.h()
                + ", F: " + now.f()
                + ", Queue: " + queue.size()
                + ", Visited: " + visited.size());
      }
    }

    return -1;
  }

}