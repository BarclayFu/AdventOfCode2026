import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Q2 {
  public static void main(String[] args) {
    try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
      int res = 0;
      StringBuilder sb = new StringBuilder();
      String line;
      while ((line = br.readLine()) != null) {
        sb.append(line);
      }
      char[] chars = sb.toString().toCharArray();
      // 每个长度都测试一下，最长也就和chars.length一样
      outer: for (int k = 1; k <= chars.length; k++) {
        char[] pattern = new char[k];
        for (int i = 0; i < sb.length(); i++) {
          char c = sb.charAt(i);
          if (c == '?')
            continue;
          int index = i % k;
          if (pattern[index] == 0) {
            pattern[index] = c;
          } else if (pattern[index] != c) {
            continue outer; // 不匹配，尝试下一个长度
          }
        }
        res += k;
        break; // 找到一个就行了，k越小越好
      }
      System.out.println(res);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}