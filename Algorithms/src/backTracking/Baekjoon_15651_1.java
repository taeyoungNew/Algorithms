package backTracking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Baekjoon_15651_1 {

  static int[] result;
  static int N;
  static int M;
  static StringBuilder sb = new StringBuilder();
  
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    String[] inputs = br.readLine().split(" ");
    
    N = Integer.parseInt(inputs[0]);
    M = Integer.parseInt(inputs[1]);
    result = new int[M];
    
    backTrack(0);
    System.out.println(sb);
    
  }
  
  public static void backTrack(int depth) {
    
    if(depth == M) {
      for(int idx = 0; idx < M; idx++) {
        sb.append(result[idx] + " ");
      }
      sb.append("\n");
      return;
    }
    
    for(int idx = 0; idx < N; idx++) {
      
      result[depth] = idx + 1;
      backTrack(depth + 1);
      
    }
    
  }

}
