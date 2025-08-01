package greedy;

import java.util.Scanner;

public class CoinProblem {

  public static void main(String[] args) {
    // 동적의 갯수가 각각 1000, 500, 100, 50, 10, 1
    // 주어진 거스름돈을 최소한의 돈의 갯수로 거슬러라
    Scanner sc = new Scanner(System.in);
    int count = 0;
    int money = sc.nextInt();
    
    while(money > 0) {
      
      if(money >= 1000) {
        count += money / 1000;
        money %= 1000;
      } else if(money >= 500 ) {
        count += money / 500;
        money %= 500;

      } else if(money >= 100) {
        count += money / 100;
        money %= 100;
      } else if(money >= 50) {
        count += money / 50;
        money %= 50;
      } else if(money >= 10) {
        count += money / 10;
        money %= 10;
      } else if(money >= 1) {
        count += money / 1;
        money %= 1;
      }
      
      
    }
    
    System.out.println(count);
    
  }
  
  
  
  
  
}
