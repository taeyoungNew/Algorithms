package sorts;

import java.util.Arrays;

public class SelectionSort3 {
  
  public static void main(String[] args) {
    int[] arr = {5, 1, 2, 5, 7, 45, 10};
    System.out.println(Arrays.toString(arr));
    selectionSort(arr);
    System.out.println(Arrays.toString(arr));
    
  }
  
  public static void selectionSort(int[] arr) {
    for(int idx = 0; idx < arr.length; idx++) {
      int min = idx;
      int j = idx + 1;
      while(j < arr.length) {  
        if(arr[j] < arr[min]) min = j;
        j++;
      }
      int temp = arr[idx];
      arr[idx] =  arr[min];
      arr[min] = temp;
      
    }
  }
}
