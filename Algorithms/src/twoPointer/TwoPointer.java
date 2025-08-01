package twoPointer;

public class TwoPointer {
  
  
  public static void main(String[] args) {
    // arrとターゲットを受け取る
    // startとendを同じ位置でsたーとする
    // startとendの範囲の和を計算する
    // ターゲットより和が大きい場合endを増加、その反対の場合
    int[] arr = {1, 2, 4, 5, 1, 12};
    int p1 = 0;
    int p2 = 0;
    int target = 6;
    int answer = 0;
    do {
      int result = 0;
      for(int idx = p1; idx < p2; idx++) {
        result += arr[idx];
      }
      
      if(target == result) {
        answer++;
        p1++;
        p2++;
      } else if(target < result) {
        p1++;
      } else {
        p2++;
      }
      
    } while(p1 < arr.length);
    
    System.out.println(answer);
    
    
  }
//  public static void twoPointer(int[] arr, int target) {
//    
//  }

}
