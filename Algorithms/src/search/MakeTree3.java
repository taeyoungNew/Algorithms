package search;

public class MakeTree3 {
  public class Node {
    int data;
    Node leftNode;
    Node rightNode;

    public Node(int data) {
      this.data = data;
      this.leftNode = null;
      this.rightNode = null;
    }

    public Node(int data, Node leftNode, Node rightNode) {
      this.data = data;
      this.leftNode = leftNode;
      this.rightNode = rightNode;
    }



    public void addLeftNode(Node leftNode) {
      this.leftNode = leftNode;
    }

    public void addRightNode(Node rightNode) {
      this.rightNode = rightNode;
    }

  }

  static Node root;

  public void makeTree(int[] arr) {
    root = makeTreeR(arr, 0, arr.length - 1);
  }

  public Node makeTreeR(int[] arr, int start, int end) {

    if (start > end) {
      return null;
    }

    Node node;
    int mid = (start + end) / 2;

    node = new Node(arr[mid]);
    node.leftNode = makeTreeR(arr, start, mid - 1);
    node.rightNode = makeTreeR(arr, mid + 1, end);

    return node;
  }


  public Node addNode(int data) {
    Node node = new Node(data);
    return node;
  }

  public static void main(String[] args) {
    MakeTree3 tree = new MakeTree3();
    int[] arr = {0, 1, 2, 3, 4, 5, 6, 7, 8};

    tree.makeTree(arr);

    
    System.out.print("search start : ");
    searchBinaryTree(8, root, 0);

  }
  
  
  public static void searchBinaryTree(int findData, Node rootNode, int edgeCnt) {
    if (rootNode == null) {
      System.out.println("not find " + findData);
      return;
    }
   
    if(findData == rootNode.data) {
      System.out.println("find " + findData + "!!, " + edgeCnt);
    } else if(findData > rootNode.data) {
      edgeCnt++;
      searchBinaryTree(findData, rootNode.rightNode, edgeCnt);
    } else if(findData < rootNode.data) {
      edgeCnt++;
      searchBinaryTree(findData, rootNode.leftNode, edgeCnt);
    }

  }
  

}
