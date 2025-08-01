package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class B156 {

  static int N;
  static int MaxWright;
  static int answer = 0;
  static boolean[] visited;
  static int[] keys;

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int[] firstInput =
        Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

    HashMap<Integer, int[]> hashMap = new LinkedHashMap<Integer, int[]>();

    N = firstInput[0];
    MaxWright = firstInput[1];

    visited = new boolean[N];
    keys = new int[N];
//    picks = new int[N];

    for (int idx = 0; idx < N; idx++) {
      int[] el = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
      keys[idx] = el[0];
      hashMap.put(el[0], el);
    }

//    System.out.println(hashMap);
    dfs(0, 0, hashMap);

  }

  public static void dfs(int weight, int dep, HashMap<Integer, int[]> hashMap) {
    
    if(dep > keys.length - 1) {
      if (weight > MaxWright) {
        return;
      
      }
    }
    System.out.println(keys[dep]);
    
    if (!visited[dep]) {

      visited[dep] = true;
      
      weight += hashMap.get(keys[dep])[0];

      if(weight == MaxWright) {
        System.out.println(weight);
      }
      
      dfs(weight, dep + 1, hashMap);
      
      visited[dep] = false;
      
    }

  }

}
