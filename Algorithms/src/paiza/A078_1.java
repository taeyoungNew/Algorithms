package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class A078_1 {

  static int W = 5;
  static int H;
  static String[][] puzzles;

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    H = Integer.parseInt(br.readLine());

    puzzles = new String[H][W];

    for (int idx = 0; idx < H; idx++) {

      puzzles[idx] = br.readLine().split("");


    }

    for (int idx = 0; idx < H; idx++) {

      for (int idx2 = 0; idx2 < W; idx2++) {

        if (!puzzles[idx][idx2].equals(".")) {
          int[] crrBlPosition = {idx, idx2};
          String target = puzzles[idx][idx2];
          checkBlock(crrBlPosition, target);

        }

      }
      System.out.println();
    }

  }

  public static void checkBlock(int[] crrBlockPosition, String target) {
    
    System.out.println(puzzles[crrBlockPosition[0]][crrBlockPosition[1]] + " : ");
    // 왼쪽확인하기
    if (crrBlockPosition[1] > 0 && !puzzles[crrBlockPosition[0]][crrBlockPosition[1] - 1].equals(".")) {
      
      System.out.print(puzzles[crrBlockPosition[0]][crrBlockPosition[1] - 1]);

    }
    // 오른쪽확인
    if(crrBlockPosition[1] < W) {
      if(crrBlockPosition[1] + 1 != W && !puzzles[crrBlockPosition[0]][crrBlockPosition[1] + 1].equals(".")) {
        System.out.print(puzzles[crrBlockPosition[0]][crrBlockPosition[1] + 1]);
      }
    }
    
    // 위쪽확인
    if(crrBlockPosition[0] > 0 && !puzzles[crrBlockPosition[0] - 1][crrBlockPosition[1]].equals(".")) {
      System.out.print(puzzles[crrBlockPosition[0] - 1][crrBlockPosition[1]]);
    }
    
    // 아래쪽확인
    if(crrBlockPosition[0] < H) {
      if(crrBlockPosition[0] + 1 != H && !puzzles[crrBlockPosition[0] + 1][crrBlockPosition[1]].equals(".")) {
        System.out.print(puzzles[crrBlockPosition[0] + 1][crrBlockPosition[1]]);
      }
    }
    
    System.out.println();
  }

}
