package formula;

// 경우의 수
public class NumberOfCases {
  public static void main(String[] args) {
    // nPr = n! / (n - r)!
    // n개의 요소중 r의 요소를 골른 경우의 수를 구하는 알고리즘
    
    int[] arr = {2, 4, 1, 65};
    int n = arr.length;
    int r = 2;
    
    
    
    System.out.println(numOfCase(n) / numOfCase(n - r));
    
  }
  
  public static int numOfCase(int num) {
    int result = 1;
    while(num > 1) {
      result *= num;
      num--;
    }
    return result;
  }
}
