package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class B053_2 {

  static int N;
  static int M;
  static int[][] arr;

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringBuilder sb = new StringBuilder();
    
    int[] inputNM = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
    
    N = inputNM[0];
    M = inputNM[1];

    arr = new int[N][M];

    int[] firstRow = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
    int[] secondRow = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

    

    // 행의 요소차이
    int rowDiff1 = firstRow[0] + firstRow[1];
    int rowDiff2 = secondRow[0] + secondRow[1];

    // 열의 요소차이
    int colDiff1 = firstRow[0] + secondRow[0];
    int colDiff2 = firstRow[1] + secondRow[1];

    System.out.println(rowDiff1);
    System.out.println(rowDiff2);
    int rowSub = rowDiff1 - rowDiff2;
    int colSub = colDiff1 - colDiff2;

    int n = secondRow[0] - firstRow[0];

    int idx = 0;
    int base = firstRow[0];
    int temp = base;

    // 첫번째요소를 행의 차를 더한다. 
    // M까지 돌았으면 첫번째요소에서 열의 차를 더하고 
    // M까지 돈다. 
    while (idx < N) {

      int idx2 = 0;
      while (idx2 < M) {
        sb.append(temp + " ");
        temp = temp + (rowDiff1);
        idx2++;
      }
      
      rowDiff1 -= rowSub;
      temp = base + (colDiff1 - colSub);
      
      
      idx++;
      sb.append("\n");
    }


    System.out.println(sb);
  }

}
