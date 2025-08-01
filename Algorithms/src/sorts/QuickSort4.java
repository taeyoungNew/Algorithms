package sorts;

import java.util.Arrays;

public class QuickSort4 {

  public static void main(String[] args) {
    int[] arr = {10, 30, 2, 5, 3, 49, 5, 2, 19};

    System.out.println(Arrays.toString(arr));
    quickSort(arr);

    System.out.println(Arrays.toString(arr));
  }

  public static void quickSort(int[] arr) {
    quickSort(arr, 0, arr.length - 1);
  }

  public static void quickSort(int[] arr, int start, int end) {
    System.out.println(start + ", " + end);
    int partStart = partition(arr, start, end);
    System.out.println(partStart);
     if(start < partStart - 1) quickSort(arr, start, partStart - 1);
     if(partStart < end) quickSort(arr, partStart, end);

  }

  public static int partition(int[] arr, int start, int end) {

    int pivot = arr[(start + end) / 2];
    System.out.println(pivot);
    while (start <= end) {

      while (arr[start] < pivot) {
        start++;
      }
      System.out.println(pivot + ", " + arr[end]);
      while (arr[end] > pivot) {
        
        end--;
      }

      if (start <= end) {
        swap(arr, start, end);
        start++;
        end--;
      }
    }

    return start;

  }

  private static void swap(int[] arr, int start, int end) {
    int temp = arr[end];
    arr[end] = arr[start];
    arr[start] = temp;
  }

}
