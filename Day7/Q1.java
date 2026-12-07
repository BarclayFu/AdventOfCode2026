import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Q1 {
  public static void main(String[] args) {
    try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
      HashMap<String, int[]> map = new HashMap<>();
      List<String> toGo = new ArrayList<>();
      String line;
      while ((line = br.readLine()) != null) {
        String[] words = line.split(" ");
        // 一共有这几种写法 判断下每个点给的是相对位置还是具体的坐标
        // A is at 10606,13707
        // B is +17,-161 from A
        // SHOVEL is between F and C
        if (words[2].equals("at")) {
          String[] xy = words[3].split(",");
          map.put(words[0], new int[] { Integer.parseInt(xy[0]), Integer.parseInt(xy[1]) });
        } else if (words[3].equals("from") && map.containsKey(words[4])) {
          String[] adds = words[2].split(",");
          int[] p = map.get(words[4]);
          map.put(words[0], new int[] { p[0] + Integer.parseInt(adds[0]), p[1] + Integer.parseInt(adds[1]) });
        } else if (words[2].equals("between") && map.containsKey(words[3]) && map.containsKey(words[5])) {
          int[] p1 = map.get(words[3]);
          int[] p2 = map.get(words[5]);
          map.put(words[0], new int[] { (p1[0] + p2[0]) / 2, (p1[1] + p2[1]) / 2 });
        } else {
          toGo.add(line);
        }
      }
      if (map.containsKey("SHOVEL")) {
        int[] res = map.get("SHOVEL");
        System.out.println(res[0] + "," + res[1]);
      }

      while (!toGo.isEmpty()) {
        List<String> toRemove = new ArrayList<>();
        for (String s : toGo) {
          String[] words = s.split(" ");
          if (words[3].equals("from") && map.containsKey(words[4])) {
            String[] adds = words[2].split(",");
            int[] p = map.get(words[4]);
            map.put(words[0], new int[] { p[0] + Integer.parseInt(adds[0]), p[1] + Integer.parseInt(adds[1]) });
            toRemove.add(s);
          } else if (words[2].equals("between") && map.containsKey(words[3]) && map.containsKey(words[5])) {
            int[] p1 = map.get(words[3]);
            int[] p2 = map.get(words[5]);
            map.put(words[0], new int[] { (p1[0] + p2[0]) / 2, (p1[1] + p2[1]) / 2 });
            toRemove.add(s);
          }
        }
        toGo.removeAll(toRemove);
        if (map.containsKey("SHOVEL")) {
          int[] res = map.get("SHOVEL");
          System.out.println(res[0] + "," + res[1]);
          break;
        }
      }

    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}