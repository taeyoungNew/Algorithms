package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

public class A025_1 {

  static int N;
  static int Weight;
  static int LimitWeight;
  static int[][] dietDay;
  static int successCnt;
  static ArrayList<Integer> answer = new ArrayList<>();

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int[] firstInput =
        Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
    
    Stack<Integer> stack = new Stack<>();

    N = firstInput[0];
    Weight = firstInput[1];
    LimitWeight = firstInput[2];
    dietDay = new int[N][2];
    
    for (int idx = 0; idx < N; idx++) {
      int[] inputs = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
      dietDay[idx] = inputs;
    }

    stack.add(Weight);
    int day = 0;
    
    while(!stack.isEmpty())  {
      
      int crrWeight = stack.pop();
      if(crrWeight > LimitWeight) continue;
      
      if(day == N) successCnt++;
      
      
      stack.add(crrWeight - dietDay[day][0]);
      stack.add(crrWeight + dietDay[day][1]);
      
      
      day++;
      
    }
    
    System.out.println(answer);
    System.out.println(successCnt);


  }


}
