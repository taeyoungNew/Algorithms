package hash;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Backjoon_17219 {
  
  public static void main(String[] args) throws NumberFormatException, IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st;
    
    StringBuilder sb = new StringBuilder();
    
    ArrayList<Integer> arr = new ArrayList<>();
    
    Map<String, String> siteMap = new LinkedHashMap<>();
    Map<String, String> passMap = new LinkedHashMap<>();
    
    st = new StringTokenizer(br.readLine());
    int n = Integer.parseInt(st.nextToken());
    int m = Integer.parseInt(st.nextToken());
    
    for(int idx = 0; idx < n; idx++) {
      
      String[] inputArr = br.readLine().split(" ");
      
      siteMap.put(inputArr[0], inputArr[1]);
      passMap.put(inputArr[1], inputArr[0]);
      
    }
    
    
    for(int idx = 0; idx < m; idx++) {
      sb.append(siteMap.get(br.readLine()));
      sb.append("\n");
    }
    
    System.out.println(sb);
//    System.out.println(passMap);
    
    
  }

}
