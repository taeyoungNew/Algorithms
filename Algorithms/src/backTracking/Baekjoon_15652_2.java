package backTracking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Baekjoon_15652_2 {
  static int N;
  static int M;
  static int[] result;
  static StringBuilder sb = new StringBuilder();

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    String[] strArr = br.readLine().split(" ");

    N = Integer.parseInt(strArr[0]);
    M = Integer.parseInt(strArr[1]);
    
    result = new int[M];
    
    backTrack(0, 0);

    System.out.println(sb);


  }

  public static void backTrack(int depth, int start) {

    if (depth == M) {
      for (int el : result) {
        sb.append(el + " ");
      }

      sb.append("\n");
      return;
    }

    for(int idx = start; idx < N; idx++) {
      
      result[depth] = idx + 1;
      backTrack(depth + 1, idx);
      
    }
    

  }

}
