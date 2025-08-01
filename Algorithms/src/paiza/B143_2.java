package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class B143_2 {

  static int[] Users;
  static int GameCnt;
  public static void main(String[] args) throws IOException{
    
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    int[] firstIn = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
    
    
    Users = new int[firstIn[0]]; 
    GameCnt = firstIn[1]; 
    
    HashMap<String, Integer> hashMap = new HashMap<>();
    
    for(int idx = 0; idx < Users.length; idx++) {
      
      hashMap.put(Integer.toString(idx + 1), 1);
    
    }
    
    for(int idx = 0; idx < GameCnt; idx++) {
      String[] jankeng = br.readLine().split(" ");
      
//      System.out.println(Arrays.toString(jankeng));
      for(int idx2 = 0; idx2 < jankeng.length; idx2++) {
        
        if(idx2 == 0) {
          
          hashMap.put(jankeng[idx2], hashMap.get(jankeng[idx2]) + hashMap.get(jankeng[idx2 + 1]));
          continue;
        
        } else {
          hashMap.remove(jankeng[idx2]);
          
        }
        
      }
      
    }
    
    
    
    int maxValue = hashMap.values().stream().max(Integer::compareTo).orElse(Integer.MIN_VALUE);
    
    
    List<String> maxKeys = hashMap.entrySet().stream().filter(entry -> entry.getValue() == maxValue).map(Map.Entry::getKey).sorted().collect(Collectors.toList());
    
    StringBuilder sb = new StringBuilder();
    
    for(String el : maxKeys) {
      sb.append(el + "\n");
    }
    
    System.out.println(sb);
    
  }
}
