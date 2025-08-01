package search;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch4 {

  
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int arrLeng = sc.nextInt();
    int[] arr = new int[arrLeng];
    for(int idx = 0; idx < arrLeng; idx++) {
      System.out.println("要素を追加");
      arr[idx] = sc.nextInt();
    }
    
    Arrays.sort(arr);
    
    System.out.println(Arrays.toString(arr));
    
    System.out.println();
    System.out.println("ターゲット = ");
    int target = sc.nextInt();
    int result = BinarySearch(arr, target);
    System.out.println("結果 = " + result);
    
  }
  
  
  public static int BinarySearch(int[] arr, int target) {
    int start = 0;
    int end = arr.length - 1;
    
    while(start <= end) {
      int mid = (start + end) / 2;
      System.out.println(arr[mid]);
      if(target == arr[mid]) {
        return mid;
      } else if(target > arr[mid]) {
        start = mid + 1;
      } else if(target < arr[mid]) {
        end = mid - 1;
      }
      
    }
    
    return -1;
    
  }
  
}
