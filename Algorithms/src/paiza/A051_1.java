package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class A051_1 {

  static int H;
  static int W;
  static int[][] grid;
  static int[][] dp;
  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int[] input = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
    
    int[] dx = {-1, 0, 1};
    int[] dy = {1, 1, 1};

    H = input[0];
    W = input[1];
    
    grid = new int[H][W];
    dp = new int[H][W];
     
    for(int idx = 0; idx < H; idx++) {
      grid[idx] = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
      Arrays.fill(dp[idx], 0);
    }
    

    for(int idx = 0; idx < W; idx++) {
      
      dp[0][idx] = grid[0][idx];
    
    }
    
    for(int idx = 1; idx < H; idx++) {
      for(int idx2 = 0; idx2 < W; idx2++) {
        // 해당요소의 바로 위의 요소 
        int maxPrev = dp[idx - 1][idx2];

        // 바로 위의 행의 대각선 왼쪽중에 가장 큰 요소를 찾기
        if (idx2 > 0) maxPrev = Math.max(maxPrev, dp[idx - 1][idx2 - 1]); 
        if (idx2 < W - 1) maxPrev = Math.max(maxPrev, dp[idx - 1][idx2 + 1]); 

        dp[idx][idx2] = grid[idx][idx2] + maxPrev;
      }
    }
    
    System.out.println(Arrays.stream(dp[H - 1]).max().orElse(0));
    
  }

}
