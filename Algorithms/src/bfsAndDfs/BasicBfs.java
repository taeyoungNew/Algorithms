package bfsAndDfs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BasicBfs {
  
  public static void main(String[] args) {
    int[][] edges = {{0, 1}, {1, 3},{1, 2}, {3, 2}, {3, 4}, {2, 4}, {3, 5}, {5, 7}, {5, 6}, {6, 8}};
    ArrayList<ArrayList<Integer>> graph = new ArrayList<ArrayList<Integer>>();
    
    int vertext = 9;
    Boolean[] vitied = new Boolean[vertext];
    
    for(int idx = 0; idx < vertext; idx++) {
      graph.add(new ArrayList<Integer>());
      vitied[idx] = false;
    }
    
    for(int[] edge : edges) {
      graph.get(edge[0]).add(edge[1]);
      graph.get(edge[1]).add(edge[0]);
      
    }
    
    
    System.out.println(graph);
    // -------------- BFS ----------------
    Queue<Integer> queue = new LinkedList<Integer>();
    
    queue.add(0);
    
    while(!queue.isEmpty()) {
      int crrVertext = queue.poll();
      
      if(!vitied[crrVertext]) {
        vitied[crrVertext] = true;
        
        
        for(int val : graph.get(crrVertext)) {
          queue.add(val);
        }
        System.out.print(crrVertext);
      }
      
    }
    
    
  }

}
