package recursuveFunc;

class Tree {
  class Node {
    int data;
    Node left; // 노드의 왼쪽 노드
    Node right; // 노드의 오른쪽 노드

    Node(int data) {
      this.data = data;
    }
  }

  public void makeTree(int[] arr) {
    makeTreeR(arr, 0, arr.length - 1);
  }

  public Node makeTreeR(int[] arr, int start, int end) {

    // 再帰関数のbreak;条件
    if (start > end)
      return null;

    int mid = (end + start) / 2;
    Node node = new Node(arr[mid]);

    makeTreeR(arr, start, mid - 1);
    makeTreeR(arr, mid + 1, end - 1);
    System.out.println();
    return node;
  }
  
}


public class MakeBinaryTree {
  public static void main(String[] args) {
    int[] arr = new int[10];

    for (int idx = 0; idx < arr.length; idx++) {
      arr[idx] = idx;
    }
    
    Tree tree = new Tree();

    tree.makeTree(arr);
//    tree.preOrder();
  }
}
