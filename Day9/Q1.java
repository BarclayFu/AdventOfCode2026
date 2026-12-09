import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Q1 {
  public static void main(String[] args) {
    char[][] map = new char[140][140];
    try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
      String line;
      int p = 0;
      while ((line = br.readLine()) != null) {
        map[p++] = line.toCharArray();
      }
      int count = 0;
      int last = -1;
      while (1 == 1) {
        for (int i = 0; i < 140; i++) {
          for (int j = 0; j < 140; j++) {
            if (map[i][j] == '.') {
              map[i][j] = check(i, j, map);
              if (map[i][j] != '.')
                count++;
            } else {
              count++;
            }
          }
        }
        if (last == count) {
          break;
        }
        last = count;
        count = 0;
      }
      long res = 0L;
      for (int i = 0; i < 140; i++) {
        for (int j = 0; j < 140; j++) {
          long factor = 1L + i + 1000L * j;
          switch (map[i][j]) {
            case '|':
              res += 2 * factor;
              break;
            case '-':
              res += 3 * factor;
              break;
            case 'F':
              res += 5 * factor;
              break;
            case '7':
              res += 7 * factor;
              break;
            case 'L':
              res += 11 * factor;
              break;
            case 'J':
              res += 13 * factor;
              break;
          }
        }
      }

      System.out.println(res);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  private static char check(int i, int j, char[][] map) {
    // 一开始假设四个方向都可以联通
    int[][] dir = {
        { -1, 0 },
        { 1, 0 },
        { 0, -1 },
        { 0, 1 }
    };

    String[] confirm = {
        "|F7",
        "|LJ",
        "-FL",
        "-7J"
    };
    boolean[] possible = new boolean[4];
    boolean[] confirmed = new boolean[4];
    int confirmedCount = 0;
    int possibleCount = 0;

    for (int d = 0; d < 4; d++) {
      int x = i + dir[d][0];
      int y = j + dir[d][1];
      if (x < 0 || x >= 140 || y < 0 || y >= 140) {
        continue;
      }
      char c = map[x][y];

      if (c == '#')
        continue;
      if (c == '.') {
        possible[d] = true;
        possibleCount++;
      } else if (confirm[d].indexOf(c) >= 0) {
        possible[d] = true;
        confirmed[d] = true;

        possibleCount++;
        confirmedCount++;
      }

    }

    if (confirmedCount == 2) {
      return get(confirmed);
    }
    if (possibleCount == 2) {
      return get(possible);
    }
    return '.';
  }

  private static char get(boolean[] dirs) {
    boolean up = dirs[0], down = dirs[1], left = dirs[2], right = dirs[3];
    if (up && down)
      return '|';
    if (up && left)
      return 'J';
    if (up && right)
      return 'L';
    if (down && left)
      return '7';
    if (down && right)
      return 'F';
    if (left && right)
      return '-';
    return '.';
  }

}