package sorts;

import java.util.Arrays;

public class QuickSort {

  public static void main(String[] args) {
    int[] arr = {3, 5, 2, 1, 5};
    
    System.out.println(Arrays.toString(arr));
    quickSort(arr);
    System.out.println(Arrays.toString(arr));

  }

  public static void quickSort(int[] arr) {
    quickSort(0, arr.length - 1, arr);

  }

  public static void quickSort(int start, int end, int[] arr) {
    int part2 = partition(start, end, arr);

    // 리턴한 값이 start보다 큰경우
    if (start < part2 - 1) {
      // 0과 리턴값 - 1을 재귀함수에 넘겨준다.
      quickSort(start, part2 - 1, arr);
    }

    // 리턴값이 end보다 작은경우 
    if (part2 < end) {
      // 
      quickSort(part2, end, arr);
    }
  }
  
  // 중앙인덱스의 값을 정하고 
  // 중앙값을 중심으로 왼쪽에는 더 작은 갑을 오른쪽에는 더 큰값을 둔다.
  private static int partition(int start, int end, int[] arr) {
    int pivot = arr[(start + end) / 2];
    // start와 end가 서로 지나치면 while문을 빠져나간다.
    while(start <= end) {
      // 중앙값의 왼쪽에 있는 값들중에 피벗값보다 작은값이면 start를 증가시키고
      // 더 큰 값이 나왔을때는 해당 start의 증가를 멈춘다.
      while(arr[start] < pivot) start++;
      
      // 중앙값의 왼쪽에 있는 값들중에 피벗값보다 큰값이면 end를 감소시키고
      // 더 작은 값이 나왔을때는 해당 end의 감소를 멈춘다.  
      while(arr[end] > pivot) end--;
      if(start <= end) {
        swap(arr, start, end);
        start++;
        end--;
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
