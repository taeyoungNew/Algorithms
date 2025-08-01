package hash;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Baekjoon_19699 {

  public static void main(String[] args) throws IOException {
    
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    StringTokenizer st;
    
    st = new StringTokenizer(br.readLine());
    
    int n = Integer.parseInt(st.nextToken());
    int m = Integer.parseInt(st.nextToken());
    
    
    
    int[] cows = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
    
    
//    for(int idx1 = 0; idx1 <= (n - (m - 1)); idx1++) {
//      for(int idx2 = idx1 + 1; idx2 <= (n - (m - 1)) + 1; idx2++) {
//        
//      }
//    }
    
    // 1 2 3 4 5 6 1 23  
    

  }
  
  public static boolean checkPrime(int param) {
    
    if(param == 2 || param == 3) {
      return true;
    } else if(param != 1) {
      for(int idx = 2; idx < Math.sqrt(param); idx++) {
        if(param % idx == 0) return false;
      }
    }
    
    return false;
    
  }

}
