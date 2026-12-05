import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;

public class Q2 {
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
    HashSet<Long> results = new HashSet<>();
    Queue<Long> q = new ArrayDeque<>();
    q.offer(0L);
    results.add(0L);

    while(!q.isEmpty()){
      long cur = q.poll();
      for(String op : operations) {
        long result = cur;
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
        if (result > 9999){
          result = cur;
        }
        if(!results.contains(result)) {
          results.add(result);
          q.offer(result);
        }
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