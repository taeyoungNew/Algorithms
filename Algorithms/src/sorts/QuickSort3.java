package sorts;

import java.util.Arrays;

public class QuickSort3 {

  public static void main(String[] args) {
    int[] arr = {6, 3, 9, 1, 2, 4, 10};

    System.out.println(Arrays.toString(arr));
    System.out.println();
    quickSort(arr, 0, arr.length - 1);
    System.out.println(Arrays.toString(arr));

  }

  public static void quickSort(int[] arr, int start, int end) {
    System.out.println("start = " +  start);
    System.out.println("end = " + end);
    int partitionStart = partition(arr, start, end);    
    System.out.println("partitionStart = " + partitionStart);
    System.out.println();
    
    // start가 
    if(start < partitionStart - 1) {
      quickSort(arr, start, partitionStart - 1);
    }
    if(partitionStart < end) {
      quickSort(arr, partitionStart, end);
    }
//    quickSort(arr, start, partitionStart);
//    quickSort(arr, partitionStart, end);

  }

  public static int partition(int[] arr, int start, int end) {
    System.out.println(Arrays.toString(arr));
    int pivot = arr[(start + end) / 2];
    System.out.println("pivot = " + pivot);

    while (start <= end) {

      while (arr[start] < pivot)
        start++;
      while (arr[end] > pivot)
        end--;

      if (start <= end) {
        swap(arr, start, end);
        start++;
        end++;
      }

    }
    
    return start;
  }

  private static void swap(int[] arr, int start, int end) {
    System.out.println("swap = " + arr[start] + ", " + arr[end]);

    int temp = arr[start];

    arr[start] = arr[end];
    arr[end] = temp;

  }

}
