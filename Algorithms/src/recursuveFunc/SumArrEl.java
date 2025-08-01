package recursuveFunc;

public class SumArrEl {

  public static void main(String[] args) {

    // ✅ 문제 설명
    // 정수 배열 arr이 주어졌을 때,
    // 재귀함수만 사용해서 배열의 모든 요소의 합을 구해보자.
    
    int[] arr = {1, 2, 3};
    int answer = arrElSum(0, arr);
    System.out.println(answer);

  }
  
  public static int arrElSum(int idx, int[] arr) {
    
    if(idx == arr.length - 1) return arr[idx];
    
    return arr[idx] + arrElSum(idx + 1, arr);
    
    
  }

}
