package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class B068_2 {

  static int N;
  static int M;
  public static void main(String[] args) throws IOException {
    
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    int[] firstInput = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
    N = firstInput[0];
    M = firstInput[1];
    
    int[][] chcolates = new int[N][M];
    
    
    for(int idx = 0; idx < N; idx++) {  
      
      int[] inputChocos = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
      for(int idx2 = 0; idx2 < inputChocos.length; idx2++) {
        
        chcolates[idx][idx2] = inputChocos[idx2];
        
      }
      
    }
    
    StringBuilder sb = new StringBuilder();

    
    boolean thatTure = true;
    
    for(int[] els : chcolates) {
      int rowSum = Arrays.stream(els).sum();
      int half = rowSum / 2;
      int sum = 0;
      boolean find = false;
      
      for(int el : els) {

        sum += el;
        if (!find) {
            sb.append("A");
            if (sum == half) find = true;
            if (sum > half) {
                thatTure = false;
                break;
            }
        } else {
            sb.append("B");
        }
        
        
      }
      
      if(!thatTure) break;
      sb.append("\n");
    }
    
    if(thatTure) {
      sb.insert(0, "Yes\n");
    } else {
      sb.setLength(0);
      sb.append("No");
    }
    
    System.out.println(sb);
    
  }

}
