import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Q2 {
  public static void main(String[] args) {
    char[][] map = new char[141][141];
    try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
      String line;
      int row = 0;
      while ((line = br.readLine()) != null) {
        map[row++] = line.toCharArray();
      }
      int res = 0;
      //正方形偏移量
      for(int z = 0;z < 141;z++){
        // 正方形水平投影长度
        for(int d = 1; d < 141 - z; d++){
          for(int i = 0; i < 141 - d - z; i++){
            for(int j = z; j < 141 - d ; j++){
              // 检查是否为正方形
              if(map[i][j] == '#' && map[i + z][j + d] == '#' && map[i + d][j - z] == '#' && map[i + d + z][j + d - z] == '#'){
                res++;
              }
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