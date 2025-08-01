package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class A025_3 {

  static int N;
  static int Weight;
  static int LimitWeight;
  static int[][] dietDay;
  static int successCnt;

  static // static ArrayList<Integer> answer = new ArrayList<>();

  Map<String, Integer> dp = new HashMap<>();

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int[] firstInput =
        Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

    N = firstInput[0];
    Weight = firstInput[1];
    LimitWeight = firstInput[2];
    dietDay = new int[N][2];
    // visited = new Boolean[N + 1][10001];

    for (int idx = 0; idx < N; idx++) {
      int[] inputs = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
      dietDay[idx] = inputs;
    }



    int result = dietFunc(0, Weight);

    System.out.println(result);

  }
  
  public static int dietFunc(int day, int weight) {
    if (weight > LimitWeight) return 0;
    if (day == N) return 1;

    String key = day + "," + weight;
    if (dp.containsKey(key)) return dp.get(key);

    int a = dietFunc(day + 1, weight - dietDay[day][0]);
    int b = dietFunc(day + 1, weight + dietDay[day][1]);

    dp.put(key, a + b);
    return a + b;
}

//  public static void dietFunc(int day, int weight) {
//    
//    
//
//    if (weight > LimitWeight)
//      return;
//
//    if (day == N) {
//      successCnt++;
//      return;
//      
//    }
//    
//    String key = day + "-" + weight;
//    
//    if (hashMap.containsKey(key)) return;
//
//
//    
//    int diet = weight - dietDay[day][0];
//    int fat = weight + dietDay[day][1];
//
//    dietFunc(day + 1, diet);
//    dietFunc(day + 1, fat);
//
//  }

}
