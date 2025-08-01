package sorts;

import java.util.Arrays;

public class InsertionSort2 {

  public static void insertionSort(int[] arr) {
    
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

  public static void main(String[] args) {
    int[] arr = {10, 3, 2, 6, 4, 1, 9};

    System.out.println(Arrays.toString(arr));
    insertionSort(arr);
    System.out.println(Arrays.toString(arr));

  }

}
