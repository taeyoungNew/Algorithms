package search;

public class MakeTree2 {


  class Node {
    Object data;
    Node left;
    Node right;

    public Node(Object data) {
      this.data = data;
      this.left = null;
      this.right = null;
    }

    public void addLeft(Node data) {
      this.left = data;
    }

    public void addRight(Node data) {
      this.right = data;
    }

  }

  public void makeTree(int[] arr, int start, int end) {
    makeRTree(arr, start, end);
  }

  public void makeRTree(int[] arr, int start, int end) {
    
    if(start >= end) return ;
    
    

  }

  public Node addNode(Object node) {
    Node n = new Node(node);

    return n;

  }

  public void preView(Node node) {
    if (node == null)
      return;

    System.out.print(node.data);
    preView(node.left);
    preView(node.right);
  }

  public void inView(Node node) {
    if (node == null)
      return;

    inView(node.left);
    System.out.print(node.data);
    inView(node.right);
  }



  public static void main(String[] args) {
    MakeTree2 tree = new MakeTree2();
    
    Node node1 = tree.addNode(1);
    Node node2 = tree.addNode(2);
    Node node3 = tree.addNode(3);
    Node node4 = tree.addNode(4);
    Node node5 = tree.addNode(5);
    Node node6 = tree.addNode(6);
    Node node7 = tree.addNode(7);
    Node node8 = tree.addNode(8);

    node1.addLeft(node2);
    node1.addRight(node3);
    node2.addLeft(node4);
    node2.addRight(node5);
    node3.addLeft(node2);
    node3.addRight(node3);
    
    
    
    
  }

}
