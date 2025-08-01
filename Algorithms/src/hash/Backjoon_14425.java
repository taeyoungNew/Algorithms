package hash;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Backjoon_14425 {

  public static void main(String[] args) throws NumberFormatException, IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st;
 // 결과 출력용 StringBuilder
    StringBuilder sb = new StringBuilder();
    
    int answer = 0;
    
    st = new StringTokenizer(br.readLine());
    
    int n = Integer.parseInt(st.nextToken());
    int m = Integer.parseInt(st.nextToken());
    
    String[] s = new String[n];
    String[] p = new String[m];
    
    Map<String, Integer> sMap = new LinkedHashMap<>();
    
    for(int idx = 0; idx < n; idx++) {
      s[idx] = br.readLine();
      sMap.put(s[idx], sMap.getOrDefault(s[idx], 0) + 1);
    }
    
    for(int idx = 0; idx < m; idx++) {
      p[idx] = br.readLine();
    }
    
    
    for(String el : p) {
      if(sMap.containsKey(el)) answer++;
    }
    
    
    sb.append(answer);
    
    System.out.println(sb);


  }

}
