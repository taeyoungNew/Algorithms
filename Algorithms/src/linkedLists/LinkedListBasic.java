package linkedLists;

import java.util.LinkedList;

public class LinkedListBasic {
  
  public static void main(String[] args) {
    LinkedList<Integer> list = new LinkedList<>();
    
    list.add(1);
    list.add(2);
    list.add(3);
    list.add(4);
    list.add(15);
    
    System.out.println(list);
    list.add(0, 0);
    System.out.println(list);
    
    
    
  }
  
}
