package search;

public class BinarySearch3 {
  public static void main(String[] args) {
    int[] arr = {9, 4, 2, 6, 1, 2, 7, 40};
//    System.out.println(Arrays.toString(arr));
    quickSort(arr);
//    System.out.println(Arrays.toString(arr));

    int result = binarySearch(arr, 1);
    System.out.println(result);


  }

  
  private static int binarySearch(int[] arr, int i) {
    int start = 0;
    int end = arr.length - 1;
    
//    int mid = (start + end) / 2;
//    System.out.println(mid);
    while(start <= end) {
      int mid = (start + end) / 2;
      System.out.println(mid);
      if(arr[mid] == i) {
        return arr[mid];
      } else if(i > arr[mid]) {
        start = mid + 1;
      } else if(i < arr[mid]) {
        end = mid - 1;
      }
      System.out.println(start + ", " + end);
    }  
    
    return  -1;
  }


  public static void quickSort(int[] arr) {
    quickSort(arr, 0, arr.length - 1);
  }
  
  public static void quickSort(int[] arr, int start, int end) {
    int part = partition(arr, start, end);
//    System.out.println(start + ", " + part);
    // par에 -1을 안해주면 1이되어 스텍오버플로우현상이 일어난다.
    if(part - 1 > start) quickSort(arr, start, part - 1);

    if(part < end) quickSort(arr, part, end);
    
    
  }


  private static int partition(int[] arr, int start, int end) {
    int pivot  = arr[(start + end) / 2];
    
    while(start <= end) {
      while(pivot > arr[start]) start++;
      while(pivot < arr[end]) end--;
      
      if(start <= end) {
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
