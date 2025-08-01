package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Stack;

public class A025_6 {



  static int N;
  static int Weight;
  static int LimitWeight;
  static int[][] dietDay;
  static int successCnt;

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int[] firstInput =
        Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

    Stack<Node> stack = new Stack<>();

    N = firstInput[0];
    Weight = firstInput[1];
    LimitWeight = firstInput[2];
    dietDay = new int[N][2];

    for (int idx = 0; idx < N; idx++) {
      int[] inputs = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
      dietDay[idx] = inputs;
    }

    Node node = new Node(Weight, null, null);

    stack.push(node);

    for(int day = 0; day < dietDay.length; day++) {

      int idx = 0;
      int statckSize = stack.size();
      while (idx < statckSize) {

        Node crrNode = stack.pop();
        
        Node left = new Node(crrNode.getData() - dietDay[day][0], null, null);
        Node right = new Node(crrNode.getData() + dietDay[day][1], null, null);

        
        crrNode.setLeftNode(left);
        crrNode.setRightNode(right);

        stack.add(left);
        stack.add(right);
        
        idx++;
      }
      
    }
    
    node.preorder(node);

  }

  static class Node {

    int data;
    Node leftNode;
    Node rightNode;

    public Node(int data, Node leftNode, Node rightNode) {
      this.data = data;
      this.leftNode = leftNode;
      this.rightNode = rightNode;
    }

    public int getData() {
      return this.data;
    }

    public Node getLeftNode() {
      return this.leftNode;
    }

    public Node getRightNode() {
      return this.rightNode;
    }

    public void setData(int data) {
      this.data = data;
    }

    public void setLeftNode(Node leftNode) {
      this.leftNode = leftNode;
    }

    public void setRightNode(Node rightNode) {
      this.rightNode = rightNode;
    }

    public void preorder(Node node) {
      if (node != null) {
        System.out.println(node.getData());
        preorder(node.leftNode);
        preorder(node.rightNode);
      }


    }
  }


}
