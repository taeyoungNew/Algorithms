package recursuveFunc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Palindrome {

  public static void main(String[] args) throws IOException {
    
    // 문제: 재귀로 회문 판별하기
    // 설명
    // 문자열이 회문인지 재귀함수를 사용해서 판단해봐.
    // 회문이란 앞뒤가 똑같이 읽히는 문자열을 말해.
    // 예를 들어 level, noon은 회문이고, hello는 회문이 아니야.
    
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    String str = br.readLine();
    
    boolean answer = palindrome(str, 0, str.length() - 1);
    
    System.out.println(answer);

  }
  
  public static boolean palindrome(String str, int p1, int p2) {
    
    if(p1 >= p2) {
      
      return true;
      
    }
    
    if(str.charAt(p1) == str.charAt(p2)) {
      
      return palindrome(str, p1 + 1, p2 - 1);
      
    } else {
      return false;
    }
    
  }

}
