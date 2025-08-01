package search;

public class MakeTree {
  
  int[] arr = {0, 1, 2, 3, 4, 5};
  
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
  
  public Node addNode(Object node) {
    Node n = new Node(node);
    
    return n;
    
  }
  
  public void preView(Node node) {
    if(node == null) return;
    
    System.out.print(node.data);
    preView(node.left);
    preView(node.right);
  }
  
  public void inView(Node node) {
    if(node == null) return;
    
    inView(node.left);
    System.out.print(node.data);
    inView(node.right);
  }
  

  
  
  
  public static void main(String[] args) {
    MakeTree tree = new MakeTree();
    
    Node node0 = tree.addNode(0);
    Node node1 = tree.addNode(1);
    Node node2 = tree.addNode(2);
    Node node3 = tree.addNode(3);
    Node node4 = tree.addNode(4);
    Node node5 = tree.addNode(5);
    
    node3.addLeft(node1);
    node3.addRight(node4);
    node1.addLeft(node0);
    node1.addRight(node2);
    node4.addRight(node5);
    
    
    tree.preView(node3);
    System.out.println();

    tree.inView(node3);
    System.out.println();
  }
  
}
