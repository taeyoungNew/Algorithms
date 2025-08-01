package hash;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Backjoon_9375 {

  public static void main(String[] args) throws NumberFormatException, IOException {
    
    //    2
    //    3
    //    hat headgear
    //    sunglasses eyewear
    //    turban headgear
    //    3
    //    mask face
    //    sunglasses face
    //    makeup face
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st;
    StringBuilder sb = new StringBuilder();
    
    int n = Integer.parseInt(br.readLine());
    if(n == 0) sb.append(0);
    for(int idx = 0; idx < n; idx++) {
      
      Map<String, Integer> map = new HashMap<>();
      int m = Integer.parseInt(br.readLine());
      
      for(int idx2 = 0; idx2 < m; idx2++) {
        String[] strArr = br.readLine().split(" ");
        map.put(strArr[1], map.getOrDefault(strArr[1], 0) + 1);
        
      }
      int result = 0;
      
      int mul = 1;
      if(map.size() > 1 || map.size() != 0) {
        for(String key : map.keySet()) {
          mul *= map.get(key) + 1;
        }
        result = mul - 1;
      }
      sb.append(result);
      sb.append("\n");
      
    }
    
    System.out.println(sb);
    
  }

}
