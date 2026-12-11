import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Q1 {
  public static void main(String[] args) {
    long res = 2026;
    try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
      String line;
      while ((line = br.readLine()) != null) {
        String[] split = line.split(" ");
        if (split.length == 5) {
          if (split[3].equals("+")) {
            res += Long.parseLong(split[4]);
          } else {
            res = Long.parseLong(split[2]) - res;
          }
        } else {
          long Y = Long.parseLong(split[8]);
          if (split[7].equals("<")) {
            if (res < Y) {
              if (split[3].equals("+")) {
                res += Long.parseLong(split[4]);
              } else {
                res = Long.parseLong(split[2]) - res;
              }
            }
          } else if (split[7].equals(">")) {
            if (res > Y) {
              if (split[3].equals("+")) {
                res += Long.parseLong(split[4]);
              } else {
                res = Long.parseLong(split[2]) - res;
              }
            }
          }
        }
      }

      System.out.println(res);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}