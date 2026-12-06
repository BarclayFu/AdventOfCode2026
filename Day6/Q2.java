import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;

public class Q2 {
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
      // 随便找一个角作为初始，找它的所有曼哈顿距离，离这个角最远的就是对角，剩下俩是邻角
      Integer start = corners.iterator().next();
      HashMap<Integer,Integer> bfsStart = bfs(nodes, start);
      int max = 0, maxNode = -1;
      for(Map.Entry<Integer,Integer> entry: bfsStart.entrySet()){
        if(entry.getValue() > max) {
          max = entry.getValue();
          maxNode = entry.getKey();
        }
      }
      //找到了最远的对角, 随便选一个邻角作为最右
      corners.remove(start);
      corners.remove(maxNode);
      Integer right = corners.iterator().next();
      HashMap<Integer, Integer> bfsRight = bfs(nodes, right);
      // 曼哈顿距离方程 
      // 任意一个点 距离原点是dOrigin = x + y, 距离最右的点是dRight = 边长 - x + y
      // 2y = dOrigin + dRight - 边长
      // y = (dOrigin + dRight - 边长) / 2;
      // x = (边长 + dOrigin - dRight) / 2；
      // 算出ID 1，2，3的相对位置

      // 67, 27
      int oneX = (max / 2 + bfsStart.get(1) - bfsRight.get(1)) / 2;
      int oneY = (bfsStart.get(1) + bfsRight.get(1) - max / 2) / 2;
      System.out.println(oneX + "," + oneY);

      int twoX = (max / 2 + bfsStart.get(2) - bfsRight.get(2)) / 2;
      int twoY = (bfsStart.get(2) + bfsRight.get(2) - max / 2) / 2;
      System.out.println(twoX + ","+ twoY);

      int threeX = (max / 2 + bfsStart.get(3) - bfsRight.get(3)) / 2;
      int threeY = (bfsStart.get(3) + bfsRight.get(3) - max / 2) / 2;
      System.out.println(threeX + ","+ threeY);
      //The light with ID 1 goes at coordinates 47,30.
      //The light with ID 2 goes at coordinates 29,59.
      //The light with ID 3 goes at coordinates 56,35.
      
      //先根据1平移对正
      int xGap = 47 - oneX;
      int yGap = 30 - oneY;
      
      twoX += xGap;
      twoY += yGap;
      System.out.println(twoX + ","+ twoY);

      threeX += xGap;
      threeY += yGap;
      System.out.println(threeX + ","+ threeY);
      // 2变成(76,12) 3变成(52, 39) 说明不对 还需要改
      // 这里我们就不费劲测试各种了转换了 直接在图里画了一下1,2,3的位置, 一眼可以看出就是以1为原点 关于y=x的对称
      // 所以这里我们再次以1为基准翻转一下 再确定平移
      int temp = oneX;
      oneX = oneY;
      oneY = temp;

      xGap = 47 - oneX;
      yGap = 30 - oneY;

      int x2026 = (max / 2 + bfsStart.get(2026) - bfsRight.get(2026)) / 2;
      int y2026 = (bfsStart.get(2026) + bfsRight.get(2026) - max / 2) / 2;

      temp = x2026;
      x2026 = y2026;
      y2026 = temp;

      x2026 += xGap;
      y2026 += yGap;

      System.out.println("答案是:" + x2026 + ","+ y2026);

    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  private static HashMap<Integer, Integer> bfs(HashMap<Integer, HashSet<Integer>> nodes, int start){
    HashMap<Integer, Integer> res = new HashMap<>();
    Queue<Integer> q = new ArrayDeque<>();

    q.offer(start);
    res.put(start, 0);

    while(!q.isEmpty()){
      int cur = q.poll();
      for(int n : nodes.get(cur)){
        if(!res.containsKey(n)){
          res.put(n, res.get(cur) + 1);
          q.offer(n);
        }
      }
    }

    return res;
  }
}