import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Q1 {
  public static void main(String[] args) {
    HashMap<Character, Integer> map = new HashMap<>();
    map.put('r', 0);
    map.put('o', 1);
    map.put('y', 2);
    map.put('g', 3);
    map.put('b', 4);
    map.put('v', 5);
    char p = 'r';
    long res = 0L;
    try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
      String line = br.readLine();
      for (char c : line.toCharArray()) {
        int cur = map.get(p);
        int next = map.get(c);
        if (next > cur) {
          res += next - cur;
        } else {
          res += 6 - cur + next;
        }
        p = c;
      }
      System.out.println(res);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}