package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class B035_1 {

  // 전달의 기록들을 보고 TOP4의 선수와 기록을 해쉬맵으로 저장한다.
  // 기록을 중심으로 내림차순으로 정렬하고 해당 값과 동일한 값을 가진 키와 밸류를 해쉬맵에 저장
  // 이번달의 기록들을 보고 TOP4의 선수의 이름과 해쉬맵에 저장한다.
  // 전번달의 TOP4와 이번달의 TOP4의 선수들을 비교한다.

  static int N;
  static int M;
  static int TopMembersCnt;

  public static void main(String[] args) throws IOException {

    HashMap<String, Integer> lastMonth = new HashMap<>();
    HashMap<String, Integer> crrMonth = new HashMap<>();


    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int[] fInt = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

    N = fInt[0];
    M = fInt[1];
    TopMembersCnt = fInt[2];

    for (int idx = 0; idx < N; idx++) {

      String[] inputs = br.readLine().split(" ");

      if (crrMonth.containsKey(inputs[1])) {
        int exVal = lastMonth.get(inputs[1]);
        lastMonth.put(inputs[1], exVal + Integer.parseInt(inputs[2]));
      } else {
        lastMonth.put(inputs[0], Integer.parseInt(inputs[1]));

      }

    }

    // System.out.println(lastMonth);
    // System.out.println();
    for (int idx = 0; idx < M; idx++) {

      String[] inputs = br.readLine().split(" ");

      if (crrMonth.containsKey(inputs[1])) {
        int exVal = crrMonth.get(inputs[1]);
        crrMonth.put(inputs[1], exVal + Integer.parseInt(inputs[2]));
      } else {
        crrMonth.put(inputs[1], Integer.parseInt(inputs[2]));

      }

    }

//    
//    HashMap<String, Integer> lastMonthTop4 = new LinkedHashMap<>();
//    List<Map.Entry<String, Integer>> entryListcrrMonth = new ArrayList<>(crrMonth.entrySet());
    List<Map.Entry<String, Integer>> entryListLastMonth = new ArrayList<>(lastMonth.entrySet());
    // 이번달 선수기록들 정렬하기
    Collections.sort(entryListLastMonth, (e1, e2) -> {
      int cmp = Integer.compare(e2.getValue(), e1.getValue());
      if (cmp == 0) {
        return e1.getKey().compareTo(e2.getKey());
      }
      return cmp;
    });
    // 전달 선수기록들 정렬하기
//    entryListLastMonth.sort(new Comparator<Map.Entry<String, Integer>>() {
//      @Override
//      public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
//        return o2.getValue() - o1.getValue();
//      }
//    });

    // 전달 TOP4구하기
//    int idx = 0;
//    for (Map.Entry<String, Integer> entry : entryListLastMonth) {
//      if (idx >= TopMembersCnt)
//        break;
//      lastMonthTop4.put(entry.getKey(), entry.getValue());
//
//      idx++;
//    }
    System.out.println(entryListLastMonth);
    
    List<Map.Entry<String, Integer>> entryListcrrMonth = new ArrayList<>(crrMonth.entrySet());
    // 이번달 선수기록들 정렬하기
    Collections.sort(entryListcrrMonth, (e1, e2) -> {
      int cmp = Integer.compare(e2.getValue(), e1.getValue());
      if (cmp == 0) {
        return e1.getKey().compareTo(e2.getKey());
      }
      return cmp;
    });
    
    int crrMonthIdx = 0;
    
    
    System.out.println(entryListcrrMonth);
    System.out.println();
    StringBuilder sb = new StringBuilder();
//    System.out.println(entryListLastMonth.get(0).getKey());

    for(int idx = 0; idx < TopMembersCnt - 1; idx++) {
      if(entryListcrrMonth.get(idx).getKey().equals(entryListLastMonth.get(idx).getKey())) {
        sb.append(entryListcrrMonth.get(idx).getKey() + " " + entryListcrrMonth.get(idx).getValue() + " " + "same");
//        sb.append("\n");
      } else {
        
        // 현재값의 선수 현재 몇버째고 저번달의 기록에서는 몇번째인지 차를 구하라
//       System.out.println(entryListcrrMonth.indexOf(entryListcrrMonth.get(idx)));
       for(int idx2 = 0; idx2 < entryListLastMonth.size(); idx2++) {
         if(entryListcrrMonth.get(idx).getKey().equals(entryListLastMonth.get(idx2).getKey())) {
           String status = idx < idx2 ? "up" : "down";
           sb.append(entryListcrrMonth.get(idx).getKey() + " " + entryListcrrMonth.get(idx).getValue() + " " + status);
           break;
         } 
       }
      }
      sb.append("\n");
    }
    System.out.println(sb);
  }
  
  

}
