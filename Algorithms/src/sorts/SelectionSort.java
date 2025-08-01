package sorts;

import java.util.Arrays;

public class SelectionSort {
  
  public static void main(String[] args) {
    int[] arr = {5, 1, 2, 5, 7, 45, 10};
    System.out.println(Arrays.toString(arr));
    selectionSort(arr);
    System.out.println(Arrays.toString(arr));
    
  }
  
  public static void selectionSort(int[] arr) {
    for(int idx = 0; idx < arr.length; idx++) {
      int min = idx; // 맨 처음 요소를 작은값으로 정의
      int j = idx + 1; // 다음 요소부터 비교해갈거라 j에 idx + 1
      
      // while을 돌린다.
      while(j < arr.length) {
        // 현재 가장 작은 값으로 정의한 값보다 작은 값이 나오면
        if(arr[min] > arr[j]) {
          // 작은 값의 index번호를 더 작은값의 index번호로 갱신
          min = j;
         
        }
        // 더 작은 값이 있을수 있으니 배열 마지막요소까지 탐색
        j++;
      }
      // while문을 빠져나오면 
      // 현재 비교대상의 값과 가장작은 값의 요소끼리 서로 자리를 바꿔준다. 
      int temp = arr[idx];
      arr[idx] = arr[min];
      arr[min] = temp;
    }
    
  }


}
