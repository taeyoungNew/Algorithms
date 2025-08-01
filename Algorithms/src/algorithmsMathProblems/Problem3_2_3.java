package algorithmsMathProblems;

import java.util.ArrayList;
import java.util.Scanner;

public class Problem3_2_3 {

  public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    ArrayList<Integer> arr = new ArrayList<>();
    int val;
    
    do {
      val = sc.nextInt();
      System.out.println(val);
      if(val != 0 && !arr.contains(val)) arr.add(val);
      
    } while(val != 0);
   
    int div = 0;
    if(arr.size() > 1 && arr.get(0) != 0) {
      div = greatComMul(arr.get(0), arr.get(1));
      
      for(int idx = 2; idx < arr.size(); idx++) {
        div = greatComMul(div, arr.get(idx));
      }
      
      
      int result = 1;
      for(int el : arr) {
        result *= el;
      }
      
      System.out.println(result / div);
    } else {
      System.out.println(0);
    }
    
    
//    System.out.println(div);

    
    
  }
  
  
  public static int greatComMul(int num, int num2) {
    
    
    while(num != 0 || num2 != 0) {
      if(num > num2 && num2 != 0) {
        num = num % num2;
      } else if(num < num2 && num != 0) {
        num2 = num2 % num;
      } else if(num == 0 || num2 == 0) {
        break;
      }
      
    }
    
    return num == 0 ? num2 : num;
  }
  
  
  
}
