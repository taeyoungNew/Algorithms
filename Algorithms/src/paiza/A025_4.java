package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;

public class A025_4 {

  static int N;
  static int Weight;
  static int LimitWeight;
  static int[][] dietDay;
  static int successCnt;
//  static Boolean[][] visited;
  static HashMap<String, Integer> hashMap =  new HashMap<>();

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int[] firstInput =
        Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

    N = firstInput[0];
    Weight = firstInput[1];
    LimitWeight = firstInput[2];
    dietDay = new int[N][2];
//    visited = new Boolean[N + 1][10001];
    
    for (int idx = 0; idx < N; idx++) {
      int[] inputs = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
      dietDay[idx] = inputs;
    }



    dietFunc(0, Weight);

    System.out.println(successCnt);

  }

  public static void dietFunc(int day, int weight) {

    if(weight > LimitWeight) return;
    
    String findKey = day + "-" + weight;
    if (hashMap.containsKey(findKey)) {
      successCnt++;
      return;
    } 
    if (day == N) {
      successCnt++;
      String key = day + "-" + weight;
      
      hashMap.put(key, weight);
      
      return;
      
    }
    
    
    
    

    int diet = weight - dietDay[day][0];
    int fat = weight + dietDay[day][1];

    dietFunc(day + 1, diet);
    dietFunc(day + 1, fat);

  }

}
