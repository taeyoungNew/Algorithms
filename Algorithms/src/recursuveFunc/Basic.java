package recursuveFunc;

public class Basic {
  
  public static void recurFunc(int param) {
    if(param == 0) return;
    
    
    int arg = param - 1;
    recurFunc(arg);
    
    System.out.println(arg);
  }
  
  
  
  public static void main(String[] args ) {
    recurFunc(19);
  }

}
