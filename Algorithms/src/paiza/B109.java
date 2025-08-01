package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class B109 {

  static int N;
  static int H;
  static int W;
  static int P;
  static int Q;
  public static void main(String[] args) throws IOException {
    
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    int[] firstInputs = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

    N = firstInputs[0];
    H = firstInputs[1];
    W = firstInputs[2];
    P = firstInputs[3];
    Q = firstInputs[4];
    
    boolean[][] seatArr = new boolean[H][W];
    
    for(int idx = 0; idx < N; idx++) {
      
      int[] input = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
      
      seatArr[input[0]][input[1]] = true;
      
    }
    
    
    int minMDis = Integer.MAX_VALUE;
    
    for(int idx = 0; idx < H; idx++) {
      for(int idx2 = 0; idx2 < W; idx2++) {
        if(!seatArr[idx][idx2]) {
          minMDis = minMDis > (Math.abs(idx - P) + Math.abs(idx2 - Q)) ? (Math.abs(idx - P) + Math.abs(idx2 - Q)) : minMDis;  
          
        }
      }
    }
    
    
    
     StringBuilder sb = new StringBuilder();
    for(int idx = 0; idx < H; idx++) {
      for(int idx2 = 0; idx2 < W; idx2++) {
        if(!seatArr[idx][idx2] && minMDis == (Math.abs(idx - P) + Math.abs(idx2 - Q))) {
          sb.append(idx + " ").append(idx2);
          sb.append("\n");
        }
      }
    }
    
    System.out.println(sb);
  }

}
