package algorithmsMathProblems;

import java.util.ArrayList;

public class Problem3_1_2 {

  public static void main(String[] args) {
    // 素因数分解
    int N = 286;
    ArrayList<Integer> arr = new ArrayList<>();

    for (int i = 2; i <= Math.sqrt(N); i++) {
      while (N % i == 0) {
        System.out.println(i);
        arr.add(i);
        N /= i;
      }
    }
    
    System.out.println(arr);

  }

}
