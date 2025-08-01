package bruteForce;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Baekjoon_2309_5 {
  static int totalSum;
  static int[] result;
  static boolean found = false;
  static int[] dwarfs;

  public static void main(String[] args) throws NumberFormatException, IOException {
    result = new int[7];
//    visited = new boolean[9];
    dwarfs = new int[9];
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    for(int idx = 0; idx < 9; idx++) {
      dwarfs[idx] = Integer.parseInt(br.readLine());
    }
    
    dfs(0, 0);
   
  }
  
  public static void dfs(int depth, int start) {
    
    if(found) return;
    
    if(depth == 7) {
      if(totalSum == 100) {
        Arrays.sort(result);
        found = true;
        for(int idx = 0; idx < 7; idx++) {
          System.out.println(result[idx]);
        }
      }
      
      return;
      
    }
    
    for(int idx = start; idx < 9; idx++) {
      totalSum += dwarfs[idx];
      result[depth] = dwarfs[idx];
      dfs(depth + 1, idx + 1);
      totalSum -= dwarfs[idx];
      
    }
  }
}
