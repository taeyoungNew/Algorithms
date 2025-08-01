package hash;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class Backjoon_11652_2 {

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
   
    // 카드의 개수값 받기
    int n = Integer.parseInt(br.readLine());
    Map<Long, Long> map = new HashMap<>();

    // 가장큰값을 받을 변수
    long maxValue = 0;
    
    // 각 카드의 개수를 맵에 저장
    for (int i = 0; i < n; i++) {
      // 각 카드에 적힌 숫자를 저장
      long num = Long.parseLong(br.readLine());
      // 해당 숫자카드의 개수를 저장
      long count = map.getOrDefault(num, 0L) + 1;
      
      // 해시맵에 카드의 번호와 개수를 저장
      map.put(num, count);
      // 저장한뒤에 가장큰값을 계속 갱신
      maxValue = Math.max(maxValue, count);
    }

    // 가장 개수가 많은 카드의 번호를 담을 변수선언
    long answer = Long.MAX_VALUE;
    // 해시맵의 각 값을 반복문으로 돌리면서 위에서 구했던 가장 큰 값과 같은 키를 구함
    for (Map.Entry<Long, Long> entry : map.entrySet()) {
      // 현재키의 값이 가장큰값과 같을 경우
      if (entry.getValue() == maxValue) {
        // answer과 현재 키를 비교하면서 가장 작은 값을 갱신 
        answer = Math.min(answer, entry.getKey());
      }
    }

    
    System.out.println(answer);

  }
}
