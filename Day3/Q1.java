import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Q1 {
  public static void main(String[] args) {
    char[][] map = new char[141][141];
    try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
      String line;
      int row = 0;
      while ((line = br.readLine()) != null) {
        map[row++] = line.toCharArray();
      }
      int res = 0;
      // 正方形长度
      for(int k = 2; k <= 141; k++){
        for(int i = 0; i <= 141 - k; i++){
          for(int j = 0; j <= 141 - k; j++){
            // 检查是否为正方形
            if(map[i][j] == '#' && map[i][j + k - 1] == '#' && map[i + k - 1][j] == '#' && map[i + k - 1][j + k - 1] == '#'){
              res++;
            }
          }
        }
      }
      System.out.println(res);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}