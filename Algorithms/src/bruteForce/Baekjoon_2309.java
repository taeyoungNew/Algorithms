package bruteForce;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Baekjoon_2309 {

  public static void main(String[] args) throws NumberFormatException, IOException {
    
    // 9개의 숫자속에서 7개의 조합을 가지고 100이 되는 조합을 찾으라 
    // 정답이 여러개인경우 아무거나 출력한다.
    
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    // 
    int n = 9;
    int[] nArr = new int[n];
    Set<Integer> hashSet = new HashSet<>();
    int[] visited = new int[n];
    
    int idx = 0;
    while(idx < n) {
      nArr[idx] = Integer.parseInt(br.readLine());
      idx++;
    }
    
    dfs(0, visited, nArr, hashSet);
    
    System.out.println(hashSet);
    
  }
  
  public static void dfs(int sum, int[] visited, int[] nArr, Set<Integer> hashSet) {
    int count = (int) Arrays.stream(visited).filter(n -> n == 1).count();


    if(count > 7 || sum > 100) return;

    for(int idx = 0; idx < 9; idx++) {
      if(visited[idx] == 0) {
        visited[idx] = 1;
        sum += nArr[idx];
        dfs(sum, visited, nArr, hashSet);
        visited[idx] = 0;
        sum -= nArr[idx];
      }
    }
    
    if(count == 7 && sum == 100) {
      System.out.println(sum);
      for(int idx = 0; idx < 7; idx++) {
        if(visited[idx] == 1) hashSet.add(nArr[idx]);
      }
      
    } 
    
  }

}
