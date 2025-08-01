package sorts;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Backjoon_2751 {

  public static void main(String[] args) throws NumberFormatException, IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringBuilder sb = new StringBuilder();
    
    int n = Integer.parseInt(br.readLine());
    
    int[] arr = new int[n];
    
    for(int idx = 0; idx < n; idx++) {
    
      arr[idx] = Integer.parseInt(br.readLine());
    
    }
    
    quickSort(arr);
    
    
    for(int el : arr) {
      sb.append(el);
      sb.append("\n");
    }
    

    System.out.println(sb);
    
  }

  
  public static void quickSort(int[] arr) {
    quickSort(arr, 0, arr.length - 1);
  }
  
  public static void quickSort(int[] arr, int start, int end) {
    int part = partition(arr, start, end);
    
    if(start < part - 1) quickSort(arr, start, part - 1);
    
    if(part < end) quickSort(arr, part, end);
    
  }
  
  public static int partition(int[] arr, int start, int end) {
    int pivot = arr[(end + start) / 2];
    
    while(start <= end) {

      while(pivot > arr[start]) start++;
      
      while(arr[end] > pivot) end--;
      
      if(start <= end) {
        swap(arr, start, end);
        start++;
        end--;
      }
    
      
    }
    
    return start++;
  }
  
  public static void swap(int[] arr, int start, int end) {
    int temp = arr[start];
    arr[start] = arr[end];
    arr[end] = temp;
  }
  
  
}
