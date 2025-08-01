package recursuveFunc;

import java.util.Scanner;

public class FibonacciNumbersDp {
  static int[] arr;
  
  public static int fibonacci(int[] arr, int n) {
    if(arr[n] != 0) {
      return arr[n];
    } else {
      arr[n] = fibonacci(arr, n - 1) + fibonacci(arr, n - 2);
      return arr[n];
    }
  }
  
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    arr = new int[n + 1];
    for(int idx = 0; idx < 3; idx++) {
      if(idx == 1 || idx == 2) arr[idx] = 0;
      arr[idx] = 1;
    }
    
    System.out.println(fibonacci(arr, n));
    
  }

}
