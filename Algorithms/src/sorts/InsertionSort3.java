package sorts;

import java.util.Arrays;

public class InsertionSort3 {

  // 삽입정렬
  public static void insertionSort(int[] arr) {
    
    // 모든 요소를 조회
    for(int idx = 1; idx < arr.length; idx++) {
      // 현재 정렬하려는 요소를 key값으로 초기화
      int key = arr[idx];
      // 비교할 요소의 순서는 key값보다 1앞에 있는 요소의 순서
      int j = idx - 1;
      
      // idx - 1번 앞에 있는 요소부터 시작하여 0번 요소까지 비교한다.
      // 그리고 key값보다 큰 요소들은 제치고 j를 하나씩 감소시킨다.
      // 만약 key이 앞에있는 요소보다 큰경우 while을 빠져나오게 되고
      while(j >= 0 && key < arr[j]) {
        // key값보다 큰 요소들은 뒤로 하나씩 땡겨서 저장
        arr[j + 1] = arr[j];
        // 1씩 j를 감소시키면서 0번 요소까지 접근한다.
        j--;
      }
      
      // while을 빠져나오면 j + 1번째에 key을 저장한다.
      arr[j + 1] = key;
    }
    
  }

  public static void main(String[] args) {
    int[] arr = {10, 3, 2, 6, 4, 1, 9};

    System.out.println(Arrays.toString(arr));
    insertionSort(arr);
    System.out.println(Arrays.toString(arr));

  }

}
