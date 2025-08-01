package recursuveFunc;

public class FindMaxVal {

  static int max;

  public static void main(String[] args) {

    int[] arr = {4, 2, 5, 7, 1, 9, 7, 10};
    max = arr[0];
    
    findMaxVal(1, arr);
    System.out.println(max);
  }


  public static void findMaxVal(int idx, int[] arr) {

    if (idx == arr.length - 1)
      return;
    
    max = max < arr[idx] ? arr[idx] : max;
    idx++;
    findMaxVal(idx++, arr);
  }

}
