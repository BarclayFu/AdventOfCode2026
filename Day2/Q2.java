import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Q2 {
  public static void main(String[] args) {
    long res = 0L;
    try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
      String line = br.readLine();
      long r = 0, o = 0, y = 0, g = 0, v = 0;
      for (char c : line.toCharArray()) {
        switch (c) {
          case 'r':
            r++;
            break;
          case 'o':
            o++;
            break;
          case 'y':
            y++;
            break;
          case 'g':
            g++;
            break;
          case 'v':
            v++;
            break;
        }
      }
      // r可以一直转 转到没有 只能选v（这一步是5） v一直转 转到最后只能选g（没有b 跳过只能选g 这一步是4）
      // g一直转 转到最后只能选y（这一步仍然是5） y一直转 转到最后只能选o（这一步仍然是5）
      res = (r + o - 1 + y - 1 + g - 1 + v - 1) * 6 + 5 + 4 + 5 + 5;
      System.out.println(res);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}