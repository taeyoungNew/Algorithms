package hash;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class BaeckJunNumCard2_copy {

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    // 숫자 카드는 정수 하나가 적혀져 있는 카드이다. 상근이는 숫자 카드 N개를 가지고 있다.
    // 정수 M개가 주어졌을 때, 이 수가 적혀있는 숫자 카드를 상근이가 몇 개 가지고 있는지 구하는 프로그램을 작성하시오.


    int n = Integer.parseInt(br.readLine());
    String cardsStr = br.readLine();
    StringTokenizer st = new StringTokenizer(cardsStr);

    int[] sangeunCards = new int[n];
    for (int idx = 0; idx < n; idx++) {
      sangeunCards[idx] = Integer.parseInt(st.nextToken());
    }

    int m = Integer.parseInt(br.readLine());
    String cardsStr2 = br.readLine();
    st = new StringTokenizer(cardsStr2);

    int[] inputCards  = new int[m];
    for (int idx = 0; idx < m; idx++) {
      inputCards[idx] = Integer.parseInt(st.nextToken());
    }

    Map<Integer, Integer> map = new LinkedHashMap<>();

    for (int el : inputCards) {
      map.put(el, 0);
    }

    for (int el : sangeunCards) {
      if (map.containsKey(el))
        map.put(el, map.getOrDefault(el, 0) + 1);
    }

    // 결과 출력용 StringBuilder
    StringBuilder sb = new StringBuilder();
    
    st = new StringTokenizer(cardsStr2);
    
    while(st.hasMoreTokens()) {
      int key = Integer.parseInt(st.nextToken());
      sb.append(map.getOrDefault(key, 0)).append(" ");
    }

    // 출력
    System.out.println(sb.toString().trim());
  }


}
