package backTracking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Baekjoon_1182_1 {

  static int start = 0;
  static int end = 0;
  static int answer = 0;
  static int N;
  static int target = 0;
  static int[] inputArr;

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    String[] inputs = br.readLine().split(" ");

    N = Integer.parseInt(inputs[0]);
    target = Integer.parseInt(inputs[1]);

    inputArr = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

    int sum = inputArr[start];

    sumSubArr(start, end, sum);
    
    System.out.println(answer);


  }

  public static void sumSubArr(int start, int end, int sum) {
    
    if(end == N - 1 || start == N - 1) {
      return;
    }
    
    
    if (sum == target) {
      answer++;
      start++;
      end++;
    }


    if (sum > target) {
      
      sum = sum + inputArr[end + 1];  
      sumSubArr(start, end + 1, sum);

    } else if (sum < target) {
      
      sum = sum - inputArr[start];
      sumSubArr(start + 1, end, sum);
    
    }

  }

}
