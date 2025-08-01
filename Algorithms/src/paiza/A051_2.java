package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class A051_2 {

  static int H;
  static int W;
  static int[][] grid;
  static int[][] dp;

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int[] inputs = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
    H = inputs[0];
    W = inputs[1];
    grid = new int[H][W];
    dp = new int[H][W];
    
    for (int idx = 0; idx < H; idx++) {
      grid[idx] = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
      if(idx == 0) {
        dp[idx] = Arrays.copyOf(grid[idx], W);
        continue;
      } 
      Arrays.fill(dp[idx], 0);
    }

    for(int idx = 1; idx < H; idx++) {
      for(int idx2 = 0; idx2 < W; idx2++) {
        
        int el1 = 0;
        int el2 = 0;
        int el3 = 0;
        
        // 대각위왼
        if(idx2 > 0) 
          el1 = dp[idx - 1][idx2 - 1];

        // 바로위
        el2 = dp[idx - 1][idx2];
        
        // 대각위오
        if(idx2 < W - 1) el3 = dp[idx - 1][idx2 + 1];
        
        dp[idx][idx2] = grid[idx][idx2] + Math.max(el1, Math.max(el2, el3));
        
      }
    }
    
    System.out.println(Arrays.stream(dp[H - 1]).max().orElse(0));

  }

}
