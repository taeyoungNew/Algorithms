package hash;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Backjoon_11652 {

  public static void main(String[] args) throws IOException {
    
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    StringBuilder sb = new StringBuilder();
    
    int n = Integer.parseInt(br.readLine());
    // 먼저 카드에 적힌 숫자를 키로 값을 개수로 저장
    Map<Long, Long> map = new HashMap<>();
    

    for(int idx = 0; idx < n; idx++) {
      
      long num = Long.parseLong(br.readLine());
      map.put(num, (long)map.getOrDefault(num, (long) 0) + 1);
      
    }
    
    // entry로 가장 큰 값을 구하고 
    long maxValue = Collections.max(map.values());
    
    ArrayList<Long> arr = new ArrayList<>();
    
    // 하나씩 꺼내면서 가장큰 값의 키를 구하여 키를 arr에 넣는다.
    map.forEach((key, val) -> {
      if(maxValue == val) {
        arr.add(key);

      }
    });
    
    // 만약 하나이상이면 arr에서 가장 작은 키를 sb에 넣는다. 
    sb.append(Collections.min(arr));
    
    System.out.println(sb);
    
    
  }

}
