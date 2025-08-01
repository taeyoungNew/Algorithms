package sorts;

import java.util.Arrays;

public class InsertionSort {

  public static void insertionSort(int[] arr) {
    
    for(int idx = 1; idx < arr.length; idx++) {
      // 현재 제일 뒤에있는 요소를 키값으로 정의
      int key = arr[idx];
      // 키값 바로 아래부터 와일을 돌릴것이기 때문에 -1을 한 
      // 요소순부터 while을 돌림 
      int j = idx - 1;
      
      // while의 조건은 
      // j가 0보다 크거나 같고 정렬하고자 하는 key보다 
      // 크면 앞으로 j를 옮김
      while(j >= 0 && arr[j] > key) {
        arr[j + 1] = arr[j];
        j--;
       
      }
      
      arr[j + 1] = key;
    }
    
  }

  public static void main(String[] args) {
    int[] arr = {10, 3, 2, 6, 4, 1, 9};

    System.out.println(Arrays.toString(arr));
    insertionSort(arr);
    System.out.println(Arrays.toString(arr));

  }

}
