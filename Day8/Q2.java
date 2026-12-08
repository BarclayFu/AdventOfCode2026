public class Q2 {
  public static void main(String[] args) {
    // 等差数列求和 第N步长度是
    // length = n * (n + 1) / 2
    String s = "jshtfdmc";
    for(long i = 100000000001345L; i < 100000000001345L + 16;i++){
      // 复制一下i
      long last = i;
      long p = i;
      while(p > 8){
        //通过长度 确定现在这个位置是第几step得到的
        // n平方 + n / 2 + 8 直接无视 n / 2 之后再补
        long n = (long) Math.floor(Math.sqrt((p - 8) * 2));
        while(n * (n + 1) / 2 + 8 < p){
          n++;
        }
        // 通过step 算上一步的长度 这样用 现在的位置-上一步的长度 就是相对位置k
        last = 8 + n * (n - 1) / 2;
        // p = 2n - k
        p = 2 * n - (p - last);
        // 一直更新 直到找到最开始seed长度内的位置
      }
      System.out.print(s.charAt((int)p - 1));
    }
    // 特定 p = ((n - 1) * n ) / 2 + k; k这里是相对位置
    // p = (n * n - n ) / 2 + k;
    // 该位置 p 是从 哪个点变换过来的呢？ 上一轮的 p = 2n - k； 
    // 代入k 上一轮的p是 2n + (n * n - n) / 2 - p
  }
}