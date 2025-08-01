package backTracking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Baekjoon_15649_1 {
  static int N;
  static int M;
  static boolean[] visited;
  static int[] result;

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    N = Integer.parseInt(br.readLine());
    M = Integer.parseInt(br.readLine());
    visited = new boolean[N + 1];
    result = new int[M];

    backtrack(0);


  }

  // N 2 M 2
  // 0 visited[1] = true result[1] 
  // 1 visited[2] = true result[1, 2]
  // 2 dept == M true => 1 2
  // visited[1] = false;
  // 1 
  public static void backtrack(int depth) {
    // M개를 다 고르면 출력
    if (depth == M) {
      for (int i = 0; i < M; i++) {
//        System.out.println(Arrays.toString(result));
        System.out.print(result[i] + " ");
      }
      System.out.println();
      return;
    }

    // 1부터 N까지 숫자를 시도
    for (int i = 1; i <= N; i++) {
      // 중복이면 건너뛰기
      if (visited[i])
        continue;

      visited[i] = true; // 숫자 사용 체크
      result[depth] = i; // 현재 수열에 추가
      backtrack(depth + 1); // 다음 자리로

      visited[i] = false; // 사용한 숫자 되돌리기 (백트래킹)
    }
  }


}
