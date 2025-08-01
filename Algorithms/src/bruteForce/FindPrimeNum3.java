package bruteForce;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedHashSet;
import java.util.Set;

public class FindPrimeNum3 {

  public static void main(String[] args) throws IOException {
    
    // 완전탐색은 요소를 방문헀다는 증거를 남기기위해 
    // boolean배열을 사용한다.
   
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringBuilder sb = new StringBuilder();
    
    Set<Integer> hashSet = new LinkedHashSet<>();

    String inputNums = br.readLine();
    boolean[] visited = new boolean[inputNums.length()];
    
    dfs(inputNums, "", visited, hashSet);
    
    for(int el : hashSet) {
      if(findPrime(el)) {
        sb.append(el);
        sb.append("\n");
      } 
    }
    
    System.out.println(sb);
    
    
  }
  
  public static void dfs(String inputNums, String crr, boolean[] visited, Set<Integer> hashSet) {
    
    if(!crr.equals("")) hashSet.add(Integer.parseInt(crr));
    
    for(int idx = 0; idx < inputNums.length(); idx++) {
      
      if(!visited[idx]) {
        
        visited[idx] = true;
        dfs(inputNums, crr + inputNums.charAt(idx), visited, hashSet);
        visited[idx] = false;
        
      }
    }
    
  }
  
  public static boolean findPrime(int param) {
    
    if(param == 2 || param == 3) {
      return true;
      
    } else if(1 == param) return false;
    for(int idx = 2; idx < Math.sqrt(param); idx++) {
      if(param % idx == 0) return false;
    }
    
    return true;
    
  }

}
