package algorithmsMathProblems;

public class Problem254_2 {

  public static void main(String[] args) {
    int n = 10;
    int answer = n - 1;
    
    for(int idx = 2; idx <= n; idx++) {
      for(int idx2 = 2; idx2 <= Math.sqrt(idx); idx2++) {
        if(idx % idx2 == 0) {
          System.out.println(idx + ", " + idx2);
          answer--;
          break;
        }      
      }
    }
    
    System.out.println(answer);
  }

}
