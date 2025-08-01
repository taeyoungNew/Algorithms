package bruteForce;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

public class FindPrimeNum2 {

  public static void main(String[] args) throws IOException {
    
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    Set<Integer> hashSet = new HashSet<>();
    
    String n = br.readLine();
    boolean[] visited = new boolean[Integer.parseInt(n)];
    
    dfs(visited, "", hashSet, n);
    
    System.out.println(hashSet);
    
    
    
  
  }
  
  // 반복하면서 방문한 곳은 true 다시 돌아왔을 때는 false로 
  public static void dfs(boolean[] visited, String crr, Set<Integer> hashSet, String inputNum) {
    if(!crr.equals("")) hashSet.add(Integer.parseInt(crr));
    
    for(int idx = 0; idx < inputNum.length(); idx++) {
      if(!visited[idx]) {
        visited[idx] = true;
        dfs(visited, crr + inputNum.charAt(idx), hashSet, inputNum);
        visited[idx] = false;
      }
    }
  }

}
