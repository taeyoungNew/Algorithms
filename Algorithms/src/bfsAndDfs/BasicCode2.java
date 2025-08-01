package bfsAndDfs;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class BasicCode2 {

  static final int MAX_N = 10;
  // N <= Vertext | E <= Edge
  static int N, E;
  // 정사각형배열
  static int[][] Graph = new int[MAX_N][MAX_N];

  public static void main(String[] args) {
    
    System.out.println("시작");
    
    try (Scanner sc = new Scanner(System.in)) {
      N = sc.nextInt(); // 노드의 갯수
      E = sc.nextInt(); // 간선의 갯수
      
      // 5, 5 
      // 간선의 갯수 for문을 반복한다.
      for (int idx = 0; idx < E; idx++) {
        int u = sc.nextInt();
        int v = sc.nextInt();

        Graph[u][v] = Graph[v][u] = 1;
      }

      bfs(0);
    }
  }

  static void bfs(int node) {
    boolean[] visited = new boolean[MAX_N];
    Queue<Integer> myQueue = new LinkedList<>();
    // visited[true, , , , , , , , , , ]
    visited[node] = true;
    // myQueue[0, ] 0부터시작
    myQueue.add(node);
    
    while (!myQueue.isEmpty()) {
      // 맨처음 나올 요소를 삭제하면서 리턴
      int curr = myQueue.remove();
      System.out.println("remove" + curr );

      // 10까지 for문을 돌림
      for (int next = 0; next < N; ++next) {
        System.out.println(myQueue);
        if (!visited[next] && Graph[curr][next] != 0) {
          visited[next] = true;
          myQueue.add(next);
        }
      }
    }
  }

}
