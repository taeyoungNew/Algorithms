package sorts;

import java.util.Arrays;

public class QuickSort5 {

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
    int partStart = partition(arr, start, end);

    if (partStart - 1 > start)
      quickSort(arr, start, partStart - 1);

    if (partStart < end)
      quickSort(arr, partStart, end);
  }

  public static int partition(int[] arr, int start, int end) {
    int pivot = arr[(start + end) / 2];

    while (start <= end) {
      while (pivot > arr[start])
        start++;

      while (pivot < arr[end])
        end--;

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
