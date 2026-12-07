
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Q2Ai {

  static final double EPS = 1e-9;

  public static void main(String[] args) {
    try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {

      HashMap<String, Integer> map = new HashMap<>();
      List<String> lines = new ArrayList<>();

      String line;

      // 1. 给所有出现的点分配下标
      while ((line = br.readLine()) != null) {
        line = line.trim();
        if (line.isEmpty())
          continue;

        lines.add(line);
        String[] words = line.split("\\s+");

        map.computeIfAbsent(words[0], k -> map.size());

        if (words[2].equals("between")) {
          map.computeIfAbsent(words[3], k -> map.size());
          map.computeIfAbsent(words[5], k -> map.size());
        } else if (words[3].equals("from")) {
          map.computeIfAbsent(words[4], k -> map.size());
        }
      }

      int n = map.size();
      int m = lines.size();

      // 2. 创建增广矩阵
      double[][] matrix = new double[m][n + 2];

      // 3. 填充矩阵
      for (int i = 0; i < m; i++) {
        String[] words = lines.get(i).split("\\s+");
        int a = map.get(words[0]);

        if (words[2].equals("at")) {
          // A = (x, y)
          String[] xy = words[3].split(",");

          matrix[i][a] = 1;
          matrix[i][n] = Integer.parseInt(xy[0]);
          matrix[i][n + 1] = Integer.parseInt(xy[1]);

        } else if (words[3].equals("from")) {
          // A - B = (dx, dy)
          int b = map.get(words[4]);
          String[] xy = words[2].split(",");

          matrix[i][a] += 1;
          matrix[i][b] -= 1;
          matrix[i][n] = Integer.parseInt(xy[0]);
          matrix[i][n + 1] = Integer.parseInt(xy[1]);

        } else if (words[2].equals("between")) {
          // 2A - B - C = 0
          int b = map.get(words[3]);
          int c = map.get(words[5]);

          matrix[i][a] += 2;
          matrix[i][b] -= 1;
          matrix[i][c] -= 1;
        }
      }

      // 4. 高斯消元
      int[] pivot = gaussian(matrix, n);

      // 5. 找到 X 所对应的行
      if (!map.containsKey("X")) {
        throw new IllegalStateException("不存在 X");
      }

      int xIndex = map.get("X");
      int row = pivot[xIndex];

      if (row == -1) {
        throw new IllegalStateException("X 无法唯一确定");
      }

      // 检查 X 是否还依赖其他未知数
      for (int j = 0; j < n; j++) {
        if (j != xIndex &&
            Math.abs(matrix[row][j]) > EPS) {
          throw new IllegalStateException("X 无法唯一确定");
        }
      }

      System.out.println(
          Math.round(matrix[row][n]) + "," +
              Math.round(matrix[row][n + 1]));

    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  static int[] gaussian(double[][] matrix, int n) {
    int m = matrix.length;

    // 记录每个未知数的主元在哪一行
    int[] pivot = new int[n];
    Arrays.fill(pivot, -1);

    int row = 0;

    for (int col = 0; col < n && row < m; col++) {

      // 1. 寻找当前列最合适的主元
      int best = row;

      for (int i = row + 1; i < m; i++) {
        if (Math.abs(matrix[i][col]) > Math.abs(matrix[best][col])) {
          best = i;
        }
      }

      // 当前列没有可用主元，跳过
      if (Math.abs(matrix[best][col]) < EPS) {
        continue;
      }

      // 2. 交换两行
      double[] temp = matrix[row];
      matrix[row] = matrix[best];
      matrix[best] = temp;

      // 3. 将主元变成 1
      double divisor = matrix[row][col];

      for (int j = col; j < n + 2; j++) {
        matrix[row][j] /= divisor;
      }

      // 4. 将当前列的其他元素变成 0
      for (int i = 0; i < m; i++) {
        if (i == row)
          continue;

        double factor = matrix[i][col];

        if (Math.abs(factor) < EPS)
          continue;

        for (int j = col; j < n + 2; j++) {
          matrix[i][j] -= factor * matrix[row][j];
        }
      }

      pivot[col] = row;
      row++;
    }

    // 检查是否存在矛盾方程
    for (int i = row; i < m; i++) {
      if (Math.abs(matrix[i][n]) > EPS ||
          Math.abs(matrix[i][n + 1]) > EPS) {
        throw new IllegalStateException("方程组无解");
      }
    }

    return pivot;
  }
}
