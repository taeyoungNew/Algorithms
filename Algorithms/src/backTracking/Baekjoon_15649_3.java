package backTracking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Baekjoon_15649_3 {
  static int N;
  static int M;
  static boolean[] visited;
  static int[] result;

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    String[] inputs = br.readLine().split(" ");

    N = Integer.parseInt(inputs[0]);
    M = Integer.parseInt(inputs[1]);
    
    
    visited = new boolean[N + 1]; // 중복을 방지및 방문기록을 하기위한 배열
    result = new int[M]; // 조합을 저장할 배열 
    
    backtrack(0);
  }

  // dept가 m과 같다면 result에 있는 요소를 M만큼 출력하고 리턴 basecase
  // 
  public static void backtrack(int depth) {
    if(depth == M) {
      for(int idx = 0; idx < M; idx++) {
        System.out.print(result[idx]);
      }
      System.out.println();
      return;
    }
    
    for(int idx = 0; idx < N; idx++) {
      if(visited[idx]) continue;
      
      result[depth] = idx + 1;
      visited[idx] = true;
      backtrack(depth + 1);
      visited[idx] = false;
    }
  
  }
}
