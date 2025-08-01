package recursuveFunc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Factorier {

  public static void main(String[] args) throws NumberFormatException, IOException {
   
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int n = Integer.parseInt(br.readLine());
    
    int answer = factorier(n);
    System.out.println(answer);

  }
  
  public static int factorier(int n) {
    
    if(n == 0) return 1;
    
    return n * factorier(n - 1);
    
    
  }

}
