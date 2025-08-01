package trees;

import java.util.Arrays;

public class TreeBasic_1 {

  class Node {

    int data;
    Node leftNode;
    Node rightNode;

    public Node() {

    }

    public Node(int data, Node leftNode, Node rightNode) {
      this.data = data;
      this.leftNode = leftNode;
      this.rightNode = rightNode;
    }

    public void setData(int data) {
      this.data = data;

    }

    public void setLeftNode(Node node) {
      this.leftNode = node;

    }

    public void setRightNode(Node node) {
      this.rightNode = node;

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

    public void settingNodes(int[] datas) {

      Arrays.stream(datas).sorted();
      boolean[] checkDatas = new boolean[datas.length];
      
      settingNodes(datas, checkDatas);

    }

    public void settingNodes(int[] datas, boolean[] checkVisited) {

      



    }


  }



  public static void main(String[] args) {
    // TODO 自動生成されたメソッド・スタブ

  }

}
