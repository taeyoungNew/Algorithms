package bfsAndDfs;

import java.util.ArrayList;
import java.util.Stack;

public class BasicDfs {

  public static void main(String args[]) {

    Stack<Integer> stack = new Stack<>();
    ArrayList<Boolean> visited = new ArrayList<Boolean>();
    // int[][] edges = new int[][] {{0, 1}, {1, 2}, {1, 6}, {1, 3}, {3, 5}, {6, 5}, {2, 3}, {2, 4},
    // {2, 7}, {4, 7}, {3, 4}};

    int[][] edges = new int[][] {{0, 1}, {1, 6}, {6, 5}, {1, 3}, {3, 5}, {1, 2}, {2, 7}, {2, 4},
        {2, 3}, {4, 7}, {3, 4}};


    
        
    int n = 8;
    ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        
    ArrayList<Integer> result = new ArrayList<Integer>();
    for (int idx = 0; idx < n; idx++)
      list.add(new ArrayList<Integer>());

    for (int[] edge : edges) {

      list.get(edge[0]).add(edge[1]);
      list.get(edge[1]).add(edge[0]);

    }


    System.out.println(list);
    ///////////////////////////////////////////////////////////////
    for (int idx = 0; idx < n; idx++) {
      visited.add(false);
    }

    stack.push(0);
    visited.set(0, true);
    // result.add(0);
    while (!stack.isEmpty()) {

      int crrNode = stack.pop();
      result.add(crrNode);
      System.out.print(crrNode + "=");
      for (int idx = 0; idx < list.get(crrNode).size(); idx++) {
        System.out.print(list.get(crrNode).get(idx));
        if (!visited.get(list.get(crrNode).get(idx))) {
          stack.push(list.get(crrNode).get(idx));
          visited.set(list.get(crrNode).get(idx), true);
          // result.add(list.get(crrNode).get(idx));
        }
      }
      System.out.println(visited);
      System.out.println();

    }

    System.out.println(result);

  }

}
