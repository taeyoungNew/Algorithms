package sorts;

import java.util.Arrays;

public class SelectionSort5 {

  public static void insertionSort(int[] arr) {
   int min;
   int count = 1;

   for(int idx = 0; idx < arr.length; idx++) {
     
     min = idx;
     while(count < arr.length) {
       
       if(arr[min] > arr[count]) min = count;
       
       count++;
     }
     
     int temp = arr[idx];
     arr[idx] = arr[min];
     arr[min] = temp;
   }
  }

  public static void main(String[] args) {
    int[] arr = {10, 3, 2, 6, 4, 1, 9};

    System.out.println(Arrays.toString(arr));
    insertionSort(arr);
    System.out.println(Arrays.toString(arr));

  }

}
