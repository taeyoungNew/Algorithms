package algorithmsMathProblems;

import java.util.Arrays;
import java.util.Scanner;

public class Problem3_3_6 {

  public static void main(String[] args) {
    // n枚のカードがあり、左からi番目のカードには整数Aが書かれています。
    // 和が100000となる2枚のカードの選びかたは何通りあるか求めなさい。
    // n = 6, cards = [99999, 1, 4, 2, 50000, 50000]
    
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int r = 2;
    int[] cards = new int[n];
    for (int idx = 0; idx < cards.length; idx++) {
      cards[idx] = sc.nextInt();
    }

    quickSort(cards);

    System.out.println(Arrays.toString(cards));
    int target = sc.nextInt();

    int p1 = 0;
    int p2 = cards.length - 1;

    while (p1 < p2) {
      if (target == cards[p1] + cards[p2]) {
        System.out.println(p1 + ", " + p2);
        p2--;
        p1++;
      } else if(target < cards[p1] + cards[p2]) {
        p2--;
      } else if(target > cards[p1] + cards[p2]) {
        p1++;
      }

    }


  }

  public static void quickSort(int[] arr) {
    quickSort(arr, 0, arr.length - 1);
  }

  public static void quickSort(int[] arr, int start, int end) {
    int part = partition(arr, start, end);
    if (part - 1 > start)
      quickSort(arr, start, part - 1);
    if (part < end)
      quickSort(arr, part, end);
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

  public static void swap(int[] arr, int start, int end) {
    int temp = arr[start];
    arr[start] = arr[end];
    arr[end] = temp;
  }

}
