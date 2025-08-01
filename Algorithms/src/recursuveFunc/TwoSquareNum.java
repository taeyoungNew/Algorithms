package recursuveFunc;

public class TwoSquareNum {

  public static void main(String[] args) {
    
    int answer = squareTwo(5);
    
    System.out.println(answer);
  }
  
  public static int squareTwo(int n) {
    
    if(n == 0) return 1;
    
    return 2 * squareTwo(n - 1);
    
  }

}
