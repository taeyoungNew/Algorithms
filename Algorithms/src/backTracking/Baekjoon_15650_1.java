package backTracking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Baekjoon_15650_1 {

  // 자연수 N과 M이 주어졌을 때, 아래 조건을 만족하는 길이가 M인 수열을 모두 구하는 프로그램을 작성하시오.
  //
  // 1부터 N까지 자연수 중에서 중복 없이 M개를 고른 수열
  // 고른 수열은 오름차순이어야 한다.
  public static int N;
  public static int M;
  public static int[] result;

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    String[] inputs = br.readLine().split(" ");
    N = Integer.parseInt(inputs[0]);
    M = Integer.parseInt(inputs[1]);

    result = new int[M];

    backTrack(0, 0);

  }

  public static void backTrack(int depth, int start) {
    
    if(depth == M) {
      for(int idx = 0; idx < M; idx++) {
        System.out.print(result[idx] + " ");
      }
      System.out.println();
      return;
    }
    
    for(int idx = start; idx < N; idx++) {
      result[depth] = idx + 1;
      backTrack(depth + 1, idx + 1);
    }
    

  }

}
