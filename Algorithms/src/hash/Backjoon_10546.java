package hash;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Backjoon_10546 {

  public static void main(String[] args) throws NumberFormatException, IOException {
    
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st;
    
    StringBuilder sb = new StringBuilder();
    
    int n = Integer.parseInt(br.readLine());
    int n2 = n - 1;
    
    Map<String, Integer> map = new HashMap<>();
    for(int idx = 0; idx < n; idx++) {
      String name = br.readLine();
      map.put(name, map.getOrDefault(name, 0) + 1);
    }
    
    for(int idx = 0; idx < n2; idx++) {
      String done = br.readLine();
      // 일단 이미 값이 있는경우
      if(map.containsKey(done)) {
        map.put(done, map.get(done) - 1);
      } 
      
    }
//    System.out.println(map);
    
    for(String el : map.keySet()) {
      if(map.get(el) > 0) {
        sb.append(el);
        sb.append("\n");
      } 
    }
    
    System.out.println(sb);
  }

}
