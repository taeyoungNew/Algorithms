package recursuveFunc;

public class ReverseCntNum {

  public static void main(String[] args) {
    // TODO 自動生成されたメソッド・スタブ

    cntNum(1, 5);
  }
  
  public static void cntNum(int idx, int num) {
    
    
    System.out.println(idx);
    if(idx == num) return;

    cntNum(idx + 1, num);
    
    
  }
  

}
