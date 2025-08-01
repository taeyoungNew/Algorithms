package backTracking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Baekjoon_15652_1 {
  static int N;
  static int M;
  static int crr = 0;
  static int[] result;
  static boolean[] visited;
  static StringBuilder sb = new StringBuilder();

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    String[] strArr = br.readLine().split(" ");

    N = Integer.parseInt(strArr[0]);
    M = Integer.parseInt(strArr[1]);
    
    visited = new boolean[N]; // 얘는 중복처리할때만 쓰자
    result = new int[M];
    
    backTrack(0, 0);

    System.out.println(sb);


  }

  public static void backTrack(int depth, int crr) {

    if (depth == M) {
      for (int el : result) {
        sb.append(el + " ");
      }

      sb.append("\n");
      return;
    }

    for(int idx = crr; idx < N; idx++) {
      
      result[depth] = idx + 1;
      
      backTrack(depth + 1, crr);
      visited[crr] = true;
      crr += 1;
    }
    

  }

}
