package sorts;

import java.util.Arrays;

public class BubleSort3 {
  
  public static void main(String args[]) {
    int[] arr = {4, 2, 3, 5, 1, 2, 8, 6, 9};
    
    Boolean swap;
    
    for(int idx = 0; idx < arr.length - 1; idx++) {
      swap = false;
      for(int idx2 = idx + 1; idx2 < arr.length; idx2++) {
        if(arr[idx] > arr[idx2]) {
          int temp = arr[idx];
          arr[idx] = arr[idx2];
          arr[idx2] = temp;
          swap = true;
        }
      }
      
      if(!swap) break;
      
    }
    
    System.out.println(Arrays.toString(arr));
  }

}
