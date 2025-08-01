package hashTable;

import java.util.LinkedList;

class HashTable {
  // 해시테이블의 저장공간인 node클래스를 작성
  class Node {
    // 키
    String key;
    // 밸류
    String value;
    
    String index;
    
    public Node(String key, String value) {
      this.key = key;
      this.value = value;
    }
    
    String getValue( ) {
      return this.value;
    }
    
    String getindex() {
      return this.index;
    }
    
    void setValue(String value) {
      this.value = value;
    }
    
  }
  
  // 해쉬테이블 체이닝방식 : 배열의 각 요소를 링크드리스트로 한다. 
  LinkedList<Node>[] data;
  
  // 해시테이블의 각 인덱스마다 링크드리스트의 크기를 정해준다.
  HashTable(int size) {
    this.data = new LinkedList[size];
  }
  
  public LinkedList<Node>[] getData() {
    return data;
  }
  
  // 해시코드를 만드는 함수
  private int getHashCode(String key) {
    int hashCode = 0;
 // 받은 문자열을 for문을 돌면서 아스키값을 더해준다. 
    for(char c : key.toCharArray()) {
      hashCode += c;
    }
    // 만들어진 해시코드 반환
    return hashCode;
  }
  
  // 해시코드를 받아서 배열방에 인덱스로 변환해주는 함수
  private  int convertToIndex(int hashCode) {
    // 받은 해시코드를 배열방의 길이로 나눈 "나머지"가 인덱스가 된다, 
    return hashCode % data.length;
  }
  

  
  // list와 찾는 키를 매개변수로 받아
  // 키를 가진 node를 반환하는 함수
  private Node searchKey(LinkedList<Node> list, String key) {
    // list가 null이면 null을 반환
    if(list == null) return null;
    // 리스트의 node를 하나씩 조회하면서 
    for(Node node : list) {
      // 받은 키값과 node의 키값이 같으면 해당 node를 반환 
      if(node.key.equals(key)) 
        return node;
    }
    // 찾는 node가 없어도 null을 반환
    return null;
  }
  
  // 데이터를 저장하는 함수
  void put(String key, String value) {
    // 키를 받아 해쉬코드로 변환
    int hashCode = getHashCode(key);
    // 해쉬코드를 인덱스로 변환
    int index = convertToIndex(hashCode);
    
//    System.out.println(key + ", " + hashCode + ", " + "index :" + index);
    // 
    LinkedList<Node> list = data[index];
    if(list == null) {
      list =  new LinkedList<Node>();
      data[index] = list;
    }
    //
    
    Node node = searchKey(list, key);
    if(node == null) {
      list.addLast(new Node(key, value));
    } else {
      node.setValue(value);
    }
  }
  
  // key를 이용하여 데이터를 가져오는 함수
  String get(String key) {
    // 받은 키를 해시토드로 변환 
    int hashCode =  getHashCode(key);
    // 해시코드로 인덱스를 받는다. 
    int index = convertToIndex(hashCode);
    // 인덱스에서 링크드리스트를 가져온다. 
    LinkedList<Node> list = data[index];
    // 해당 인덱스의 링크드리스트와 키를 넘겨서 키에 해당하는 노드를 가져온다.
    Node node = searchKey(list, key);
    // node가 null이면 Not found를 아니면 해당 노드의 value를 반환
    return node == null ? "not found" : node.value;
    
  }
  
  String getindex(String key) {
    
    return null;
  }
}

public class BasicHashTableChaining {

  public static void main(String[] args) {
    HashTable hash = new HashTable(3);
    
    hash.put("일이야", "일입니다.");
    hash.put("이야", "이입니다.");
    hash.put("삼이야", "삼입니다.");
    hash.put("사야", "사사입니다.");
    hash.put("오야", "오오입니다.");
    
//    System.out.println(hash.get("일이야"));
//    System.out.println(hash.get("이야"));
//    System.out.println(hash.get("삼이야"));
//    System.out.println(hash.get("사야"));
//    System.out.println(hash.get("오야"));
    
    
//    System.out.println(Arrays.toString(hash.getData()));
    
    
    
    for(int idx = 0; idx < hash.getData().length; idx++) {
      for(hashTable.HashTable.Node el : hash.getData()[idx]) {
          System.out.println(el.value);
        
      }
    }
    
    System.out.println();
    
    hash.put("one", "one");
    
    for(int idx = 0; idx < hash.getData().length; idx++) {
      for(hashTable.HashTable.Node el : hash.getData()[idx]) {
          System.out.println(el.value);
        
      }
    }
    
    
  
  }
  
}
