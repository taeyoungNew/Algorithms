package sorts;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Backjoon_1181 {

  public static void main(String[] args) throws NumberFormatException, IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringBuilder sb = new StringBuilder();

    int n = Integer.parseInt(br.readLine());

    ArrayList<String> strArr = new ArrayList<>();

    for (int idx = 0; idx < n; idx++) {
      String el = br.readLine();
      if (!strArr.contains(el)) {
        strArr.add(el);
      }
    }

    quickSort(strArr);

    int p1 = 0;
    int p2 = p1 + 1;

    while (p2 < strArr.size()) {

      if (strArr.get(p1).length() == strArr.get(p2).length() ) {
        // 같은 길이의 요소의 시작부분을 p1 끝부분을 p2라고 하고 
        // 그 부분배열만 떼서 정렬하고 기존 배열에 합친다. 
        while( p2 < strArr.size() && strArr.get(p1).length() == strArr.get(p2).length()) p2++;
        List<String> copyArr = strArr.subList(p1, p2);
        Collections.sort(copyArr);
        int i = 0;
        for (int idx = p1; idx < p2; idx++) {
          strArr.set(idx, copyArr.get(i));
          i++;
        }
        p1 = p2;
        p2 = p1 + 1;
       
      } else {
        while (strArr.get(p1).length() == strArr.get(p2).length())
          p2++;

        List<String> copyArr = strArr.subList(p1, p2);
        Collections.sort(copyArr);

        int i = 0;
        for (int idx = p1; idx < p2; idx++) {
          strArr.set(idx, copyArr.get(i));
          i++;
        }


        p1 = p2;
        p2 = p1 + 1;
      }
    }
//    if(!check) Collections.sort(strArr);


    for (

    String el : strArr) {
      sb.append(el);
      sb.append("\n");
    }

    System.out.println(sb);

  }

  public static void quickSort(ArrayList<String> arr) {
    quickSort(arr, 0, arr.size() - 1);
  }


  public static void quickSort(ArrayList<String> arr, int start, int end) {

    if (start < end) {
      int part = partition(arr, start, end);
      quickSort(arr, start, part - 1);
      quickSort(arr, part, end);
    }
  }

  private static int partition(ArrayList<String> arr, int start, int end) {
    // TODO 自動生成されたメソッド・スタブ
    int pivotIdx = start + (int) (Math.random() * (end - start + 1));

    // 중앙값의 길이
    int pivot = arr.get(pivotIdx).length();

    while (start <= end) {
      while (pivot > arr.get(start).length())
        start++;
      while (pivot < arr.get(end).length())
        end--;

      if (start <= end) {
        swap(arr, start, end);
        start++;
        end--;
      }
    }

    return start;
  }

  private static void swap(ArrayList<String> arr, int start, int end) {
    String temp = arr.get(start);
    arr.set(start, arr.get(end));
    arr.set(end, temp);
  }
}
