import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Q1 {
  public static void main(String[] args) {
    try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
      String line;
      long res = 1L;
      for (int block = 0; block < 5; block++) {
        int p = 0;
        List<char[]> map = new ArrayList<>();
        while ((line = br.readLine()) != null && !line.isEmpty()) {
          char[] cur = line.toCharArray();
          map.add(cur);
        }
        char[][] grid = map.toArray(new char[0][]);
        int x = grid.length, y = grid[0].length;
        long sum = 0;
        for (int i = 0; i < x; i++) {
          for (int j = 0; j < y; j++) {
            if (grid[i][j] == '@') {
              dfs(i, j, grid, 0);
              sum += minPath;
              minPath = Integer.MAX_VALUE;
            }
          }
        }
        res *= sum;
      }
      System.out.println(res);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  private static int minPath = Integer.MAX_VALUE;

  private static void dfs(int i, int j, char[][] grid, int path) {
    if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] == '#') {
      return;
    }

    if (grid[i][j] == 'S') {
      minPath = Math.min(minPath, path);
      return;
    }

    if (path > minPath)
      return;

    char temp = grid[i][j];
    grid[i][j] = '#';

    dfs(i + 1, j, grid, path + 1);
    dfs(i - 1, j, grid, path + 1);
    dfs(i, j + 1, grid, path + 1);
    dfs(i, j - 1, grid, path + 1);

    grid[i][j] = temp;
  }

}