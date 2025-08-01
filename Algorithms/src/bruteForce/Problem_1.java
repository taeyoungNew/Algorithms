package bruteForce;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Problem_1 {

  public static void main(String[] args) throws NumberFormatException, IOException {
    
    
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    int n = Integer.parseInt(br.readLine());
    int dept = 0;
    
    search(dept, n);

  }
  
  public static void search(int dept, int n) {
    
    
    System.out.println(dept);
    if(dept == n) return;
    search(dept + 1, n);
    
  }

}
