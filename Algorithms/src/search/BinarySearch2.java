package search;

import java.util.Arrays;

public class BinarySearch2 {
  public static void main(String[] args) {
    int[] arr = {9, 4, 2, 6, 1, 2, 7, 40};
    System.out.println(Arrays.toString(arr));
    quickSort(arr);
    System.out.println(Arrays.toString(arr));

    int result = binarySearch(arr, 40);
    System.out.println(result);


  }

  private static int binarySearch(int[] arr, int target) {
    int row = 0, high = arr.length - 1;
    
    
    while(row <= high) {
      int mid = (row + high) / 2;
      if(arr[mid] == target) {
        return mid;
      } else if(arr[mid] > target) {
        high = mid - 1;
      } else if(arr[mid] < target) {
        row = mid + 1; 
      }
    }
    return -1;
  }


  private static void quickSort(int[] arr) {
    quickSort(arr, 0, arr.length - 1);


  }

  private static void quickSort(int[] arr, int start, int end) {
    int part = partition(arr, start, end);

    if (part - 1 > start) {
      quickSort(arr, start, part - 1);
    }

    if (part < end) {
      quickSort(arr, part, end);
    }

  }

  private static int partition(int[] arr, int start, int end) {
    int pivot = arr[(start + end) / 2];

    while (start <= end) {
      while (arr[start] < pivot)
        start++;

      while (arr[end] > pivot)
        end--;

      if (start <= end) {
        swap(arr, start, end);
        start++;
        end--;
      }
    }
    return start;
  }



  public static void swap(int[] arr, int start, int end) {
    int temp = arr[start];
    arr[start] = arr[end];
    arr[end] = temp;

  }

}
