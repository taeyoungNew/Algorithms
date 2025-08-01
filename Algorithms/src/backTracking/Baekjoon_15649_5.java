package backTracking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Baekjoon_15649_5 {
  static int N;
  static int M;
  static boolean[] visited;
  static int[] result;

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    N = Integer.parseInt(br.readLine());
    M = Integer.parseInt(br.readLine());
    
    visited = new boolean[N];
    result = new int[M];
    
    backtrack(0);
    
  }
  
  public static void backtrack(int depth) {
    
    if(depth == M) {
      for(int idx = 0; idx < M; idx++) {
        System.out.print(result[idx] + " ");
      }
      System.out.println();
      return;
    }
    
    for(int idx = 0; idx < N; idx++) {
      if(visited[idx]) continue;
      
      visited[idx] = true;
      result[depth] = idx + 1;
      backtrack(depth + 1);
      
      visited[idx] = false;
      
    }
    
  }
  
  

  
}
