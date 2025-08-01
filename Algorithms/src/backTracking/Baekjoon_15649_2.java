package backTracking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Baekjoon_15649_2 {
  static int N;
  static int M;
  static boolean[] visited;
  static int[] result;

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    String[] inputs = br.readLine().split(" ");

    N = Integer.parseInt(inputs[0]);
    M = Integer.parseInt(inputs[1]);
    
    
    visited = new boolean[N + 1];
    result = new int[M];
    
    backtrack(0);
  }

  // N 2 M 2
  // 0 visited[1] = true result[1] 
  // 1 visited[2] = true result[1, 2]
  // 2 dept == M true => 1 2
  // visited[1] = false;
  public static void backtrack(int depth) {
//    System.out.println(depth);
    if(depth == M) {
      for(int idx = 0; idx < M; idx++) {
        System.out.print(result[idx] + " ");
      }
      System.out.println();
      return;
    }
    for(int idx = 0; idx <  N; idx++) {
      
      if(visited[idx]) continue;
      
      visited[idx] = true;
      result[depth] = idx + 1;
      backtrack(depth + 1);
      
      visited[idx] = false;
        
    }
  
  }
}
