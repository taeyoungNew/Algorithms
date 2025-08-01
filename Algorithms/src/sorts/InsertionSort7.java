package sorts;

import java.util.Arrays;

public class InsertionSort7 {
  
  public static void main(String[] args) {
    int[] arr = {5, 1, 2, 5, 7, 45, 10};
    System.out.println(Arrays.toString(arr));
    selectionSort(arr);
    System.out.println(Arrays.toString(arr));
    
  }
  
  // key값을 하나 정하고 key값의 앞에 있는 요소들을 
  // 하나씩 조회하면서 key값보다 큰 요소들은 하나씩 뒤로 할당하면서 제친다.
  // key값보다 작은 값이 나오면 그 바로 뒤의 배열방에 key을 배치한다.
  public static void selectionSort(int[] arr) {
    
    for(int idx = 1; idx < arr.length; idx++) {
      int key = arr[idx];
      int j = idx - 1;
      
      while(j >= 0 && key < arr[j]) {
        arr[j + 1] = arr[j];
        j--;
      }
      
      arr[j + 1] = key;
      
    }
  }
}
