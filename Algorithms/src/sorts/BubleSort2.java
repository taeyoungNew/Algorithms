package sorts;
import java.util.ArrayList;
import java.util.Arrays;

public class BubleSort2 {
  
  public static void main(String args[]) {
    int[] arr = {4, 2, 3, 5, 1, 2, 8, 6, 9};
    ArrayList<Integer> arrList = new ArrayList<>();
    
    for(int idx = 0; idx < arr.length; idx++) {
      int temp = 0;
      for(int idx2 = idx + 1; idx2 < arr.length; idx2++) {
        if(arr[idx] > arr[idx2]) {
          temp = arr[idx2];
          arr[idx2] =arr[idx];
          
          arr[idx] = temp;
        }
      }
    }
    
    System.out.println(Arrays.toString(arr));
    System.out.println();
    ///////////////////////////////////////////////////////////////
    int[] arr2 = {1,4,2,3,1,2,5,6,3,4,1,2,3,1,2,10};
    
    for(int idx1 = 0; idx1 < arr2.length -1; idx1++) {
      for(int idx2 = idx1 + 1; idx2 < arr2.length; idx2++) {
        if(arr2[idx1] > arr2[idx2]) {
          int temp = arr2[idx2];
          arr2[idx2] = arr2[idx1];
          arr2[idx1] = temp;
          
        }
      }
    }
    System.out.println(Arrays.toString(arr2));
    ///////////////////////////////////////////////////////////////
    
  }

}
