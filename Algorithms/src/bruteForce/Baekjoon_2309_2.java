package bruteForce;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Baekjoon_2309_2 {

  // 9명
  static int[] arr = new int[9];
  // 조합의 개수
  static int[] selected = new int[7];
  // 답을 찾았을 때 재귀를 멈출 조건
  static boolean found = false;;

  public static void main(String[] args) throws NumberFormatException, IOException {
    
    
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    for(int idx = 0; idx < arr.length; idx++) {
      int num = Integer.parseInt(br.readLine());
      arr[idx] = num;
    }
    
    dfs(0, 0, 0);
    
    System.out.println(Arrays.toString(selected));
   
  }
  
  // dept는 깊이
  // sum은 조합의 함
  // start는 순환을 돌때 어디서 부터 시작하는지 
  public static void dfs(int dept, int sum, int start) {

    if(found) return;
    
    if(dept == 7) {
      if(sum == 100) {
        for(int el : selected) {
          System.out.println(el);
        }
        found = true;
      }
      return; 
    }
    for(int idx = start; idx < 9; idx++) {
      
      selected[dept] = arr[idx];
      dfs(dept + 1, sum + arr[idx], start + 1);
      
    }
    

  }

}
