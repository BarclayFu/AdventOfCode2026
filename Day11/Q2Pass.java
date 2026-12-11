import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Q2Pass {
  public static void main(String[] args) {
    List<long[]> res = new ArrayList<>();
    res.add(new long[] { 2026, 2026 });
    // 区间优化
    try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
      String line1;
      List<String> ls = new ArrayList<>();
      while ((line1 = br.readLine()) != null) {
        ls.add(line1);
      }
      for (int i = ls.size() - 1; i >= 0; i--) {
        System.out.println("第" + (172 - i) + "轮:" + set.size());
        String line = ls.get(i);
        String[] split = line.split(" ");
        if (split.length == 5) {
          if (split[3].equals("+")) {
            long add = Long.parseLong(split[4]);
            List<long[]> now = new ArrayList<>();
            for (long[] cur : res) {
              now.add(new long[] { cur[0] - add, cur[1] - add });
            }
            res = now;
          } else {
            long minus = Long.parseLong(split[2]);
            List<long[]> now = new ArrayList<>();
            for (long[] cur : res) {
              now.add(new long[] { minus - cur[0], minus - cur[1] });
            }
            res = now;
          }
        } else {
          long Y = Long.parseLong(split[8]);
          long add = 0;
          long minus = 0;
          if (split[3].equals("+")) {
            add = Long.parseLong(split[4]);
          } else {
            minus = Long.parseLong(split[2]);
          }
          if (split[7].equals("<")) {
            HashSet<Long> now = new HashSet<>();
            for (long cur : set) {
              if (cur >= Y) {
                now.add(cur);
              }
              if (split[3].equals("+")) {
                cur -= add;
              } else {
                cur = minus - cur;
              }
              if (cur < Y) {
                now.add(cur);
              }
            }
            set = now;
          } else if (split[7].equals(">")) {
            HashSet<Long> now = new HashSet<>();
            for (long cur : set) {
              if (cur <= Y) {
                now.add(cur);
              }
              if (split[3].equals("+")) {
                cur -= add;
              } else {
                cur = minus - cur;
              }
              if (cur > Y) {
                now.add(cur);
              }
            }
            set = now;
          }
        }
      }

      System.out.println(set.size());
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}