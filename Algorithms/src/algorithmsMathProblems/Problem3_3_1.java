package algorithmsMathProblems;

public class Problem3_3_1 {
  // 2C1, 8C5, 7P2, 10P3のアルゴリズムを作成
  
  public static void main(String[] args) {
    
    System.out.println(cNumscase(2, 1));
    System.out.println(cNumscase(8, 5));
    System.out.println(pNumscase(7, 2));
    System.out.println(pNumscase(10, 3));
    
  }
  
  public static int cNumscase(int n1, int n2) {
    
    
    return nNums(n1) / nNums(n2) * nNums(n1 -  n2);
  }
  
  public static int pNumscase(int n1, int n2) {
    
    return nNums(n1) /nNums(n1 -  n2);
  }
  
  public static int nNums(int n) {
    int result = 1;
    while(n > 1) {
      result *= n;
      n--;
    }
    
    return result;
    
  }
}
