package hash;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Backjoon_1620_copy {
  
  
  public static void main(String[] args) throws IOException {
    // 입력값 받기
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st;
    
    // 결과 출력용 StringBuilder
    StringBuilder sb = new StringBuilder();
    
    st = new StringTokenizer(br.readLine());
    
    // 도감에 수록되어 있는 포켓몬의 개수 N
    int n = Integer.parseInt(st.nextToken());
//    내가 맞춰야 하는 문제의 개수 M
    int m = Integer.parseInt(st.nextToken());
    
    Map<String, Integer> map = new LinkedHashMap<>();
    Map<Integer, String> intMap = new LinkedHashMap<>();
    
    for(int idx = 0; idx < n; idx++) {
      String name = br.readLine();
      map.put(name, idx + 1);
      intMap.put(idx + 1, name);
      
    }
    
    System.out.println(map);
    System.out.println(intMap);
    
    ArrayList<Object> arr = new ArrayList<>();
    
    
    for(int idx = 1; idx <= m; idx++) {
      String el = br.readLine();
      System.out.println(el);
      if(el.chars().allMatch(Character::isDigit)) {
        sb.append(intMap.get(el));
      } else {
        sb.append(map.get(el));
      }
    }
    
    

    System.out.println(sb);
    
    
  }

}
