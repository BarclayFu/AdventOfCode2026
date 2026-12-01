import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Q2 {
  public static void main(String[] args) {
    HashMap<Integer, Integer> map = new HashMap<>();
    try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
      String line;
      while ((line = br.readLine()) != null) {
        int num = Integer.parseInt(line);
        map.put(num, map.getOrDefault(num, 0) + 1);
      }
      List<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());
      list.sort((a, b) -> a.getValue().compareTo(b.getValue()));
      long res = 1;
      for(int i = 0; i < 3; i++) {
        res *= (long) list.get(i).getKey();
      }
      System.out.println(res);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}