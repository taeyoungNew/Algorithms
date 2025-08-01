package bfsAndDfs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;



public class BasicCode3 {
  public static void main(String[] args) {
    // Graph g = new Graph(9);
    //
    // g.addEdge(0, 1);
    // g.addEdge(1, 2);
    // g.addEdge(1, 3);
    // g.addEdge(2, 3);
    // g.addEdge(2, 4);
    // g.addEdge(3, 4);
    // g.addEdge(3, 5);
    // g.addEdge(5, 6);
    // g.addEdge(5, 7);
    // g.addEdge(6, 8);
    //
    // g.dfs();


    // ArrayList<ArrayList<Integer>> vertexs = new ArrayList<>();
    int[][] edges = new int[][] {{0, 1}, {0, 2}, {0, 4}, {1, 2}, {2, 3}, {2, 4}, {3, 4}, {3, 5}};

    int n = 6;

    ArrayList<ArrayList<Integer>> list = new ArrayList<>();
    for (int idx = 0; idx < n; idx++)
      list.add(new ArrayList<Integer>());

    for (int[] edge : edges) {
      list.get(edge[0]).add(edge[1]);
      list.get(edge[1]).add(edge[0]);
      // System.out.println(edge[0] + " = " + list.get(edge[0]));
      // System.out.println(edge[1] + " = " + list.get(edge[1]));
      // System.out.println(edge[1] + " = " + list[edge[1]]);
    }
    //
    // for(int idx = 0; idx < n; idx++) {
    // for(int idx2 = 0; idx2 < list.get(idx).size(); idx2++) {
    // System.out.print(list.get(idx).get(idx2) + "");
    // }
    // System.out.println();
    // }

    // [[1, 2, 4], [0, 2], [0, 1, 4, 3], [2, 4, 5], [0, 2, 3], [3]]
    System.out.println(list);

    // DFS
    Stack<Integer> stack = new Stack<Integer>();
//    Boolean[] visitedList = new Boolean[n];
    ArrayList<Boolean> visitedList = new  ArrayList<Boolean>();

    for (int idx = 0; idx < n; idx++) {
      visitedList.add(false);
    }

    stack.push(0);
    visitedList.set(0, true);
    // stack이 비어지때까지 while문을 돌림
    while (!stack.isEmpty()) {
      // System.out.println(stack);
      // 맨위의 노드를 꺼내서
      int crrNode = stack.pop();
      System.out.print(crrNode + "=");
      // 그노드가 인접해있는 노드들을 출력하고
      for (int idx = 0; idx < list.get(crrNode).size(); idx++) {
        System.out.print(list.get(crrNode).get(idx));
//        System.out.println( idx + "=" + visitedList[idx]);
        // 인접한 노드들의 방문여부를 확인 방문을 안헀다면 true값을 넣는다.
        if (!visitedList.get(list.get(crrNode).get(idx)) ) {
          visitedList.set(list.get(crrNode).get(idx), true);
          // 그리고 방문하지 않은 노드를 stack에 쌓아준다.
          stack.push(list.get(crrNode).get(idx));
        }
      }
      System.out.println(visitedList);
      System.out.println();
     }
  }


}


class Graph {

  // ノード
  class Node {
    int data;
    // 連携されているノードをLinkedListで表現
    LinkedList<Node> adjacent;
    boolean marked; // ノードに訪問したかチェック

    Node(int data) {
      this.data = data;
      this.marked = false;
      adjacent = new LinkedList<>();
    }
  }

  Node[] nodes;


  // 인수의 수만큼 Node타입 배열을 생성
  Graph(int size) {
    nodes = new Node[size];
    for (int idx = 0; idx < size; idx++) {
      nodes[idx] = new Node(idx);
    }
  }

  // 각 인접한 노드들을 정의하는 메서드
  void addEdge(int i1, int i2) {
    // 각 두 노드를 받아
    Node n1 = nodes[i1];
    Node n2 = nodes[i2];
    // 서로의 adjacent에 존재하지않으면 추가해준다.
    if (!n1.adjacent.contains(n2)) {
      n1.adjacent.add(n2);
    }
    if (!n2.adjacent.contains((n1))) {
      n2.adjacent.add(n1);
    }
  }


  void dfs() {
    dfs(0);
  }

  void visit(Node n) {
    System.out.print(n.data);
  }


  // dfs関数
  void dfs(int index) {
    Node root = nodes[index];
    Stack<Node> stack = new Stack<Node>();
    stack.push(root);
    root.marked = true;

    while (!stack.isEmpty()) {
      // 현재의 노드를 꺼내서
      Node r = stack.pop();
      // 가져온 노드의 인접노드들을 for문으로 돌리면서
      // 현재의 노드에서
      for (Node n : r.adjacent) {
        // 방문하지 않았다면 true를 새김
        if (n.marked == false) {
          n.marked = true;
          // 노드들을 stack에 쌓아줌
          stack.push(n);
        }
      }
      visit(r);
    }
  }


}


