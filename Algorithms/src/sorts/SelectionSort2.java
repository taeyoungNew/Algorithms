package sorts;

import java.util.Arrays;

public class SelectionSort2 {
  
  public static void main(String[] args) {
    int[] arr = {5, 1, 2, 5, 7, 45, 10};
    System.out.println(Arrays.toString(arr));
    selectionSort(arr);
    System.out.println(Arrays.toString(arr));
    
  }
  
  public static void selectionSort(int[] arr) {
    for(int idx = 0; idx < arr.length; idx++) {
      int min = idx; // 가장 앞에 있는 값을 작은요소로 가정한다.
      int j = idx + 1;  // min의 다음요소부터 조회
      while(j < arr.length) {
        // 만약 가장 작은요소라고 가정한 값보다 작은 값이 나오면 
        if(arr[j] < arr[min])
          min = j;  // 그 값의 인덱스를 min변수에 넣는다.
        
        j++;
      }
      // while문을 빠져나오고 
      // idx의 요소와 가장 작은 요소를 스왑해준다.
      int temp = arr[idx];
      arr[idx] = arr[min];
      arr[min] = temp;
    }
  }
}
