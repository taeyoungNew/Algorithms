package formula;

// 경우의 수
public class NumberOfCasesNoDup {
  public static void main(String[] args) {
    // nCr = n! / r!(n - r)!
    // n개의 요소중 r개의 요소를 조합
    // 순서가 달라도 같은 요소끼리의 조합은 제외
    
    int[] arr = {2, 4, 1, 65};
    int n = arr.length;
    int r = 2;
    
//    int n1 = numOfCase(n1);
//    int r1 = 
    
    System.out.println(numOfCase(n) / (numOfCase(r) * numOfCase(n - r)));
    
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
