package sorts;

import java.util.Arrays;

public class QuickSort2 {


  public static void main(String[] args) {
    int[] arr = {8, 3, 1, 5, 2, 7, 4, 5, 3, 4, 10, 2, 2};
    
    System.out.println(Arrays.toString(arr));
    quickSort(arr, 0, arr.length - 1);
    System.out.println(Arrays.toString(arr));
  }

  public static void quickSort(int[] arr, int start, int end) {
    int pL = start;
    int pR = end;
    int pivot = arr[(pL + pR) / 2];

    do {
      while (arr[pL] < pivot) {
        pL++;
      }

      while (arr[pR] > pivot) {
        pR--;
      }

      swap(arr, pL, pR);
      pL++;
      pR--;

    } while (pL <= pR);

    if (start < pR) {
      quickSort(arr, start, pR);
    }
    if (pL < end) {
      quickSort(arr, pL, end);
    }
  }

  private static void swap(int[] arr, int start, int end) {
    System.out.println("swap = " + arr[start] + ", " + arr[end]);

    int temp = arr[start];

    arr[start] = arr[end];
    arr[end] = temp;

  }

}
