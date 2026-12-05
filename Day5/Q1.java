import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Q1 {
  //我们这里就不读了 直接转成9个方法
  // [oct] [*5] [bksp] [1->9] [6] [*7] [0->7] [/3] [1]
  public static void main(String[] args) {
    List<String> operations = new ArrayList<>();
    operations.add("oct");
    operations.add("*5");
    operations.add("bksp");
    operations.add("1->9");
    operations.add("6");
    operations.add("*7");
    operations.add("0->7");
    operations.add("/3");
    operations.add("1");
    List<List<String>> paths = new ArrayList<>();
    for(int i = 0; i < operations.size(); i++) {
      List<String> path = new ArrayList<>();
      path.add(operations.get(i));
      for(int j = 0; j < operations.size(); j++) {
        path.add(operations.get(j));
        for(int k = 0; k < operations.size(); k++) {
          path.add(operations.get(k));
          paths.add(new ArrayList<>(path));
          path.remove(path.size() - 1);
        }
        path.remove(path.size() - 1);
      }
    }
    HashSet<Long> results = new HashSet<>();
    for(List<String> path : paths) {
      long result = 0;
      for(String op : path) {
        switch(op) {
          case "oct":
            result = oct(result);
            break;
          case "*5":
            result = multiplyBy5(result);
            break;
          case "bksp":
            result = bksp(result);
            break;
          case "1->9":
            result = oneToNine(result);
            break;
          case "6":
            result = six(result);
            break;
          case "*7":
            result = multiplyBy7(result);
            break;
          case "0->7":
            result = zeroToSeven(result);
            break;
          case "/3":
            result = divideBy3(result);
            break;
          case "1":
            result = one(result);
            break;
        }
        results.add(result);
      }
    }
    long res = 0;
    for(long r : results) {
      res += r;
    }
    System.out.println(res);
  }

  private static long oct(long n) {
    return Long.parseLong(Long.toString(n, 8));
  }

  private static long multiplyBy5(long n) {
    return n * 5;
  }

  private static long bksp(long n) {
    return n / 10;
  }

  private static long oneToNine(long n) {
    return Long.parseLong(Long.toString(n).replace('1', '9'));
  }

  private static long six(long n) {
    if(n == 0) return 6;
    return n * 10 + 6;
  }

  private static long multiplyBy7(long n) {
    return n * 7;
  }

  private static long zeroToSeven(long n) {
    return Long.parseLong(Long.toString(n).replace('0', '7'));
  }


  private static long divideBy3(long n) {
    return n / 3;
  }

  private static long one(long n) {
    if(n == 0) return 1;
    return n * 10 + 1;
  }

}