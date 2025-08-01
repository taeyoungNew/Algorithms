package algorithmsMathProblems;

import java.util.ArrayList;
import java.util.Scanner;

public class Problem3_2_2 {

  public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    ArrayList<Integer> arr = new ArrayList<>();
    int val;
    do {
      val = sc.nextInt();
      System.out.println(val);
      if(val != 0 && !arr.contains(val)) arr.add(val);
      
    } while(val != 0);
    
    System.out.println(arr);
    
    System.out.println();
    
    int div = greatComDiv(arr.get(0), arr.get(1));
    
    
    for(int idx = 2; idx < arr.size(); idx++) {
       div = greatComDiv(div, arr.get(idx));
    }
    
    System.out.println(div);
    
  }
  
  
  public static int greatComDiv(int num, int num2) {
    
    while(num != 0 || num2 != 0) {
      System.out.println(num + ", " + num2);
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
