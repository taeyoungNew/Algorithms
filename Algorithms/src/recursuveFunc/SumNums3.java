package recursuveFunc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SumNums3 {

  public static void main(String[] args) throws NumberFormatException, IOException {
    // TODO 自動生成されたメソッド・スタブ
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    int n = Integer.parseInt(br.readLine());
    
    int answer = sumNums(n);
    
    System.out.println(answer);

  }
  
  // 5
  // 4
  // 3
  // 2
  // 1
  public static int sumNums(int n) {
    if(n < 1) return 0;
    
    return n + sumNums(n - 1);
  }

}
