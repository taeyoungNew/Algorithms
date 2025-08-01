package recursuveFunc;

public class SubArray2 {

  static int[] arr = {2, 3, 1, 2, 4, 3};
  static int target = 7;
  static int answer = Integer.MAX_VALUE;

  public static void main(String[] args) {

    int answer = subArr(0, 0, 0, arr[0]);

    System.out.println(answer);

  }


  // 첨엔 한요소를 두 포인터(p1, p2)가 가리킴
  // target과 비교해가면서
  // 타겟보다 부분합이 작으면 p2를
  // 더 크면 p1을 증가시키면서 부분합을 구한다.
  // p2를 증가시킬때는 더하고 p1을 증가시킬때는 감소
  // 부분수열의 길이를 저장할 변수도 필요
  // 가장짧은 배열의 길이를 구하라
  // 타겟을 찾은 부분배열의 길이를 저장
  // 새롭게 타겟을 찾았ㅇ
  public static int subArr(int start, int end, int sumLeng, int sumResult) {
    if(end == arr.length - 1) return sumLeng;
    
    if(sumResult == target) {
      if(answer > sumLeng) {
        answer = sumLeng;
      }
      start++;
      end++;
    }
    
    if(sumResult < target) {
      end++;    
      sumResult = sumResult + arr[end];
      sumLeng++;
    } else if(sumResult > target) {
      sumResult = sumResult - arr[start];
      start++;
      sumLeng--;
    }

    return subArr(start, end, sumLeng, sumResult);


  }

}
