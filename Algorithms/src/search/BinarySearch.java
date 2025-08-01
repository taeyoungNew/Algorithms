package search;

class Tree {
  class Node {
    int data;
    Node left; // 0
    Node right; // 3

    Node(int data) {
      this.data = data;
    }

  }

  Node root;

  // 配列を受け取りTreeを作る関数
  public void makeTree(int[] a) {
    root = makeTreeR(a, 0, a.length - 1);
  }

  /////////////////////////////////////////////////////////
  public Node makeTreeR(int[] a, int start, int end) {
    // startがendより大きくなった場合再帰関数を終了
    if (start > end)
      return null;

    // 受け取ったstartとendの中間値を求める
    // 0 1 2 3  
    int mid = (start + end) / 2;
    Node node = new Node(a[mid]);
    node.left = makeTreeR(a, start, mid - 1);
    node.right = makeTreeR(a, mid + 1, end);

    return node;

  }

  public void searchBTree(Node n, int find) {
    if (find < n.data) {
      System.out.println("Data is smaller than " + n.data);
      searchBTree(n.left, find);
    } else if (find > n.data) {
      System.out.println("Data is bigger than " + n.data);
      searchBTree(n.right, find);
    } else {
      System.out.println("Data Find");
    }
  }
}


public class BinarySearch {
  public static void main(String[] args) {
    int[] arr = new int[15];

    for (int idx = 0; idx < arr.length; idx++) {
      arr[idx] = idx;
    }

    Tree t = new Tree();
    t.makeTree(arr);
    t.searchBTree(t.root, 2);
  }

}
