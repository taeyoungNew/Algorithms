package recursuveFunc;

public class CntNum {

  public static void main(String[] args) {
    // TODO 自動生成されたメソッド・スタブ

    cntNum(5);
  }
  
  public static void cntNum(int num) {
    
    if(num == 0) return;
    
    System.out.println(num);
    cntNum(num - 1);
    
    
  }
  

}
