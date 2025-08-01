package recursuveFunc;

public class ReverseStr {

  // ✅ 문제 설명
  // 하나의 문자열 S가 주어진다.
  // 이 문자열을 재귀함수만을 이용해서 뒤집어서 출력해보자.

  static String answer = "";
  public static void main(String[] args) {
    String str = "hello";
    int length = str.length(); 
  
    answer = reverseStr(0, length, str);
    
    System.out.println(answer);
    
  }
  
  public static String reverseStr(int dept, int length, String str) {
    
   if(dept == length) return str;
   String c = str.substring(0, 1);
   str = str.substring(1);
   return reverseStr(dept + 1, length, str) + c;
   
  }

}
