package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class B095_2 {

  static int answer = 0;
  static int N;
  static int M;
  // 음정
  static int[] hzArr;
  static int[] singers;

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    int[] inputFirst =
        Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

    N = inputFirst[0];
    M = inputFirst[1];

    singers = new int[N];
    hzArr = new int[M];

    for (int idx = 0; idx < singers.length; idx++) {
      singers[idx] = 100;
    }

    for (int idx = 0; idx < M; idx++) {
      hzArr[idx] = Integer.parseInt(br.readLine());
    }

    // System.out.println(Arrays.toString(hzArr));

    int singerIdx = 0;
    int hzIdx = 0;
    for (int idx = 0; idx < N * M; idx++) {

      int diff = Math.abs(hzArr[hzIdx] - Integer.parseInt(br.readLine()));

      int deduction = 0;

      if (diff <= 5) {
        deduction = 0;
      } else if (diff <= 10) {
        deduction = 1;
      } else if (diff <= 20) {
        deduction = 2;
      } else if (diff <= 30) {
        deduction = 3;
      } else {
        deduction = 5;
      }


      singers[singerIdx] = Math.max(0, singers[singerIdx] - deduction);


      hzIdx++;

      if (hzIdx == M) {
        hzIdx = 0;
        singerIdx++;
      }
    }


    System.out.println(Arrays.stream(singers).max().orElse(0));

  }

}

