package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class B053_1 {

  static int N;
  static int M;
  static int[][] arr;

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringBuilder sb = new StringBuilder();

    int[] inputNM = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

    N = inputNM[0];
    M = inputNM[1];

    int[] firstInputRow =
        Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
    int[] secondInputRow =
        Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();


    int answer[][] = new int[N][M];

    answer[0][0] = firstInputRow[0];
    answer[0][1] = firstInputRow[1];

    answer[1][0] = secondInputRow[0];
    answer[1][1] = secondInputRow[1];

    for (int idx = 0; idx < M; idx++) {

      if (idx == 0 || idx == 1)
        continue;

      // 행구하기
      answer[1][idx] = answer[1][idx - 1] + (answer[1][idx - 1] - answer[1][idx - 2]);


    }


    for (int idx = 0; idx < N; idx++) {

      // 3행부터
      if (idx >= 2) {
        answer[idx][0] = answer[idx - 1][0] + (answer[idx - 1][0] - answer[idx - 2][0]);
        answer[idx][1] = answer[idx - 1][1] + (answer[idx - 1][1] - answer[idx - 2][1]);
      }
      for (int idx2 = 0; idx2 < M; idx2++) {

        if (idx2 == 0 || idx2 == 1)
          continue;

        answer[idx][idx2] = answer[idx][idx2 - 1] + (answer[idx][idx2 - 1] - answer[idx][idx2 - 2]);

      }

    }


    for (int[] elArr : answer) { 
      
      for(int idx = 0; idx < M; idx++) {
        
        if(idx == M -1) {
          sb.append(elArr[idx]);
        } else {
          sb.append(elArr[idx] + " ");
        }
        
      }

      sb.append("\n");

    }

    System.out.println(sb);

  }

}
