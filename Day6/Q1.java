import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

public class Q1 {
  public static void main(String[] args) {
    HashMap<Integer, HashSet<Integer>> nodes = new HashMap<>();
    try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
      String line;
      while ((line = br.readLine()) != null) {
        //每个node建图
        String[] parts = line.split("-");
        int key = Integer.parseInt(parts[0]);

        String value = parts[1];
        String[] valueParts = value.split(",");

        for (String part : valueParts) {
          int neighbor = Integer.parseInt(part);
          nodes.computeIfAbsent(key, k -> new HashSet<>()).add(neighbor);
          nodes.computeIfAbsent(neighbor, k -> new HashSet<>()).add(key);
        }
      }
      HashSet<Integer> corners = new HashSet<>();
      for (Map.Entry<Integer, HashSet<Integer>> entry : nodes.entrySet()) {
        HashSet<Integer> values = entry.getValue();
        //找四个角
        if(values.size() == 2){
          corners.add(entry.getKey());
        }
      }
      //找四个角 然后找这个角的两个连接点 这个连接点取交集 去掉来的角本身 剩下的就是内圈的角
      //一直循环下去 直到剩最后一个
      HashSet<Integer> previous = new HashSet<>();

      while(!corners.isEmpty()){
        System.out.println("当前层的角：" + corners);
        if (corners.size() == 1) break;
        HashSet<Integer> next = new HashSet<>();
        HashSet<Integer> current = new HashSet<>();
        for (Integer corner : corners) {
          HashSet<Integer> values = new HashSet<>(nodes.get(corner));
          values.removeAll(previous);
          Iterator<Integer> it = values.iterator();
          Integer first = it.next();
          Integer second = it.next();
          HashSet<Integer> left = nodes.get(first);
          HashSet<Integer> right = nodes.get(second);

          HashSet<Integer> intersection = new HashSet<>(left);
          intersection.retainAll(right);

          intersection.remove(corner);

          intersection.removeAll(corners);
          next.addAll(intersection);

          current.add(first);
          current.add(second);
        }
        corners = next;
        previous = current;
      }

      
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}