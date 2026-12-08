public class Q1 {
  public static void main(String[] args) {
    StringBuilder sb = new StringBuilder();
    sb.append("jshtfdmc");
    int p = 1;
    while (sb.length() < 1361) {
      String s = sb.substring(p - 1, p - 1 + p);
      p++;
      String reversed = new StringBuilder(s).reverse().toString();
      sb.append(reversed);
    }
    System.out.println(sb.substring(1345 - 1, 1360));
  }
}