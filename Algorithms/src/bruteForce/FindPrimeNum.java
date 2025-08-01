package bruteForce;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

public class FindPrimeNum {

  public static Set<Integer> numberSet = new HashSet<>();
  
  public static void main(String[] args) throws IOException {
    
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    String numbers = br.readLine();
    
    boolean[] visited = new boolean[numbers.length()];
    
//    System.out.println(Arrays.toString(visited));
    
    // numbers : 13
    // ""
    // [false, false]
    dfs(numbers, "", visited);
    
    System.out.println(numberSet);
  }
  
  
  
  // 1. nums : 13, crr : "", visited : [false, false], idx : 0
  // 2. nums : 13, crr : "1", visited : [true, false], idx : 1, numberSet [1, ]
  // 3. nums : 13, crr : "13", visited : [true, true], numberSet [1, 13] return 
  // 2. nums : 13, crr : "1", visited : [false, false], return 
  // 1. visited [false, true] idx : 1
  // 4. nums : 13, crr : ""
  static void dfs(String nums, String crr, boolean[] visited) {
    
    if(!crr.equals("")) numberSet.add(Integer.parseInt(crr));
    System.out.println(crr);
    
    for(int idx = 0; idx < nums.length(); idx++) {
      if(!visited[idx]) {
        visited[idx] = true;
        dfs(nums, crr + nums.charAt(idx), visited);
        visited[idx] = false;
      }
    }
    
  }

}
