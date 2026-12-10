import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;

public class Q2 {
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
        long sum = 0;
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
        res *= bfs(cur, grid);
        System.out.println(res);
      }
      System.out.println(res);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  private static char[][] shelter;

  private static int bfs(char[][] cur, char[][] grid) {

    Queue<char[][]> queue = new ArrayDeque<>();
    HashSet<String> visited = new HashSet<>();

    queue.offer(cur);
    visited.add(charToString(cur));

    int path = 0;

    while (!queue.isEmpty()) {
      int size = queue.size();

      for (int i = 0; i < size; i++) {
        char[][] now = queue.poll();

        if (Arrays.deepEquals(now, shelter)) {
          return path;
        }

        // 尝试四种指令
        for (int dir = 0; dir < 4; dir++) {
          char[][] next = move(now, dir, grid);

          String key = charToString(next);

          if (visited.add(key)) {
            queue.offer(next);
          }
        }
      }
      path++;
    }

    return -1;
  }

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

}