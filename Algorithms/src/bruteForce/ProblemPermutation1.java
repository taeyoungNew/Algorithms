package bruteForce;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ProblemPermutation1 {
  
  public static void main(String[] args) throws NumberFormatException, IOException {
//    🧩 문제: N과 M (1) – 순열
//    자연수 N과 M이 주어졌을 때,
//    1부터 N까지의 수 중에서 중복 없이 M개를 고른 모든 순열을 구하라.
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int n = Integer.parseInt(br.readLine());
    int m = Integer.parseInt(br.readLine());
    
    int[] seleted = new int[n];
    boolean[] visit = new boolean[n];
    
    
    
  }
  
  // m만큼 돌리면서 요소를 저장
  // 
  
  public static void permutation(int dept, int n, int m, int[] seleted, boolean[] visit) {
    
    for(int idx = 0; idx < n; idx++) {
     
      if(!visit[idx]) {
        visit[idx] = true;
        permutation(dept, seleted, visit);
      }
      
    }
    
  }

}
