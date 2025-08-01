package bfsAndDfs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class BasicCode {

  public static void main(String[] args) {
    
    // create the adjacency list
    // { {2, 3, 1}, {0}, {0, 4}, {0}, {2} }
    ArrayList<ArrayList<Integer>> adj = new  ArrayList<>();
    adj.add(new ArrayList<>(Arrays.asList(2, 3, 1)));
    adj.add(new ArrayList<>(Arrays.asList(0)));       
    adj.add(new ArrayList<>(Arrays.asList(0, 4)));       
    adj.add(new ArrayList<>(Arrays.asList(0)));          
    adj.add(new ArrayList<>(Arrays.asList(2)));          
    
    System.out.println(adj);
    
    // 시작점
    int src = 0;
    ArrayList<Integer> ans = bfsOfGraph(adj, src);
    for (int i : ans) {
        System.out.print(i + " ");
    }
}
  

  // 2차원 ArrayList arr와 int형 s를 받는다.
  static ArrayList<Integer> bfsOfGraph(ArrayList<ArrayList<Integer>> arr, int s) {
    // vertext에 arr의 길이를 대입
    int vertext = arr.size();
//    System.out.println(arr.size());
    
    // ArrayList res를 생성
    ArrayList<Integer> res = new ArrayList<>();
    
    // q Queue생성
    Queue<Integer> q = new LinkedList<>();
    
    // 방문한 노드인지 확인하는 배열을 vertext길이만큼 만듦
    boolean[] visited = new boolean[vertext];
    
    
    // s = 0부터 시작하니까 배열 0에 방문했다는 증거로 true
    visited[s] = true;
    // 탐색한 노드값 0 
    q.add(s);
    
    // q가 비어있지않다면
    while(!q.isEmpty()) {
      // 현재 가리키고이는 노드
      int curr = q.poll();
      res.add(curr);
      
      // 현재노드(배열)의 요소들을 for문으로 돌리면서
      for(int x : arr.get(curr)) {
        System.out.println(x);
        System.out.println(visited[x]);
        // visited가 null이면 true를 넣는다.
        if(!visited[x]) {
          visited[x] = true;
          // q에 x를 넣음 
          q.add(x);
        }
      }
    }
    
    return res;
  }

}
