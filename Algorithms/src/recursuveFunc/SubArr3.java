package recursuveFunc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SubArr3 {
  //  수 배열 arr과 정수 target이 주어졌을 때,
  //  배열의 연속된 부분 배열 중에서 합이 target 이상이 되는 가장 짧은 길이를 찾아라.
  //  단, 반드시 재귀를 사용해서 구현하라.
  static int[] nArr;
  static int target;
  static int subSum;
  static int answer = Integer.MAX_VALUE;
  public static void main(String[] args) throws NumberFormatException, IOException {
    
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int n = Integer.parseInt(br.readLine());
    System.out.println("타겟을 입력");
    target = Integer.parseInt(br.readLine());
    nArr = new int[n];
    
    subSum = nArr[0];
    for(int idx = 0; idx < n; idx++) {
      int el = Integer.parseInt(br.readLine());
      nArr[idx] = el;
    }
    
    subArr(0, 0, nArr[0]);
    answer = answer == Integer.MAX_VALUE ? -1 : answer;
    
    System.out.println("answer = " + answer);
    
  }
  
  public static void subArr(int p1, int p2, int sum) {
    
    if(sum >= target) {
      answer = Math.min(answer, p2 - p1 + 1);
      subArr(p1 + 1, p2, sum - nArr[p1]);
    } else {
      if(p2 < nArr.length - 1) {
        subArr(p1, p2 + 1, sum + nArr[p2]);
      }
    }
    
  }

}
