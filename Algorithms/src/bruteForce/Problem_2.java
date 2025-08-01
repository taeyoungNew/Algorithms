package bruteForce;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Problem_2 {

  // static int[] seleted;

  public static void main(String[] args) throws NumberFormatException, IOException {

    // 문제: 자연수 N과 M이 주어졌을 때, 1부터 N까지의 수 중에서 중복 없이 M개를 고른 조합을 모두 출력하는 프로그램을 작성하시오.
    // 입력: 두 정수 N, M (1 ≤ M ≤ N ≤ 8)
    //
    // 출력: 한 줄에 하나씩 조합을 사전순으로 출력
    // (각 수는 공백으로 구분)

    // 일단 1부터 n까지의 숫자를 재귀로 탐색해보자

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    int n = Integer.parseInt(br.readLine());
    int m = Integer.parseInt(br.readLine());

    while (1 > n || n > 8 && 1 > m || m > 8) {
      System.out.println("다시 입력해주세요");
      n = Integer.parseInt(br.readLine());
      m = Integer.parseInt(br.readLine());
    }

    int[] arr = new int[n];
    for (int idx = 0; idx < n; idx++) {
      arr[idx] = idx + 1;

    }
    
    
    System.out.println(Arrays.toString(arr));
    
    
    search(1, n, m, 0, arr);

  }

  public static void search(int dept, int n, int m, int start, int[] arr) {

    if (dept == n) {
      System.out.println();
      return;
    }

    for (int idx = start; idx < n; idx++) {
       System.out.print(arr[idx]);
       search(dept + 1, n, m, start + 1, arr);
    }

  }

}
