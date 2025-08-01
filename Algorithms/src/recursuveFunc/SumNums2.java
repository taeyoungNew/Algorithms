package recursuveFunc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


// 문제: 1부터 N까지 합 구하기 (재귀로)
public class SumNums2 {

  static int answer = 0;
  
  public static void main(String[] args) throws NumberFormatException, IOException {
    
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    int n = Integer.parseInt(br.readLine());
    
    answer = sumNums(n);
    
    System.out.println(answer);
    
  }
  
  public static int sumNums(int n) {
    
    if(n < 1) return 0 + n;
    
    return sumNums(n - 1);    
  }
  

}
