package poNumSysTems;

import java.util.ArrayList;

public class Binary {

  public static int binaryFunc(int num) {
    StringBuilder sb = new StringBuilder();
    ArrayList<Integer> result = new ArrayList<Integer>();
    String answer = null;
    while (num >= 1) {
      result.add(num % 2);
      num = num / 2;
      
    }
    
    for(int el : result.reversed()) {
      answer = sb.append(el + "").toString();
    }
    
    return Integer.parseInt(answer);
  }

  public static void main(String[] args) {
   System.out.println(binaryFunc(27));
  }

}
