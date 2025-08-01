package algorithmsMathProblems;

public class Problem254 {

  public static void main(String[] args) {
    int n = 10;
    int start = 3;
    int answer = 1;
    while(start <= n) {
      if(start % 2 != 0 || start % 3 != 0 || start % 5 != 0 || start % 7 !=0) answer++; 
      
      start++;
    }
    
    System.out.println(answer);
  }

}
