import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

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
        System.out.println("第" + (172 - i) + "轮");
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
              long small = Math.min(minus - cur[0], minus - cur[1]);
              long big = Math.max(minus - cur[0], minus - cur[1]);
              now.add(new long[] { small, big });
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
            List<long[]> now = new ArrayList<>();
            for (long[] cur : res) {
              long l = cur[0];
              long r = cur[1];

              // 情况一：没有执行指令
              long nl = Math.max(l, Y);
              long nr = r;
              if (nl <= nr) {
                now.add(new long[] { nl, nr });
              }

              // 情况二：执行了指令，先进行逆运算
              if (split[3].equals("+")) {
                nl = l - add;
                nr = r - add;
              } else {
                nl = minus - r;
                nr = minus - l;
              }

              // 再检查执行条件 acc < Y
              nr = Math.min(nr, Y - 1);

              if (nl <= nr) {
                now.add(new long[] { nl, nr });
              }
            }
            res = now;
          } else if (split[7].equals(">")) {
            List<long[]> now = new ArrayList<>();

            for (long[] cur : res) {
              long l = cur[0];
              long r = cur[1];

              // 情况一：没有执行指令
              long nl = l;
              long nr = Math.min(r, Y);

              if (nl <= nr) {
                now.add(new long[] { nl, nr });
              }

              // 情况二：执行了指令
              if (split[3].equals("+")) {
                nl = l - add;
                nr = r - add;
              } else {
                nl = minus - r;
                nr = minus - l;
              }

              // 再检查执行条件 acc > Y
              nl = Math.max(nl, Y + 1);

              if (nl <= nr) {
                now.add(new long[] { nl, nr });
              }
            }

            res = now;
          }

        }
        res = merge(res);
      }

      long ans = 0;
      for (long[] pair : res) {
        ans += pair[1] - pair[0] + 1;
      }
      System.out.println(ans);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  static List<long[]> merge(List<long[]> res) {
    res.sort((a, b) -> Long.compare(a[0], b[0]));

    List<long[]> merged = new ArrayList<>();

    for (long[] cur : res) {
      if (merged.isEmpty()) {
        merged.add(cur);
        continue;
      }

      long[] last = merged.get(merged.size() - 1);

      if (cur[0] <= last[1] + 1) {
        last[1] = Math.max(last[1], cur[1]);
      } else {
        merged.add(cur);
      }
    }

    return merged;
  }
}