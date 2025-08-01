package bruteForce;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Baekjoon_2309_3 {

  static int[] arr = new int[9];
  static int[] selected = new int[7];
  static boolean found = false;;

  public static void main(String[] args) throws NumberFormatException, IOException {
    
    
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    for(int idx = 0; idx < arr.length; idx++) {
      int num = Integer.parseInt(br.readLine());
      arr[idx] = num;
    }
    
    dfs(0, 0, 0);
    
    System.out.println(Arrays.toString(selected));
   
  }
  
  public static void dfs(int dept, int sum, int start) {

    if (found)
      return;

    if(dept == 7) {
      if(sum == 100) {
        Arrays.sort(selected);
        for(int idx = 0; idx < 7; idx++) {
          System.out.println(selected[idx]);
        }
        found = true;
      }
      
      return;
    }
    
    for(int idx = start; idx < 9; idx++) {
      selected[dept] = arr[idx];
      dfs(dept + 1, sum + arr[idx], idx + 1);
    }

  }

}
