package hashTable;

import java.util.Hashtable;


public class BasicHashTable {

  public static void main(String[] args) {
    // 
    Hashtable<Integer, String> hash = new Hashtable<>();
    
    // 挿入 put저장
    hash.put(1, "mat");
    hash.put(2, "matth");
    hash.put(3, "kang");
    hash.put(4, "min");
    hash.put(5, "yeong");
    hash.put(6, "sung");
    hash.put(7, "hit");

    // 検索
    System.out.println(hash.get(1));
    System.out.println(hash.get(2));
    System.out.println(hash.get(3));
    System.out.println(hash.get(4));
    System.out.println(hash);
    // 長さ
    System.out.println(hash.size());
    
    // データ変更
    hash.replace(1, "smith");
    System.out.println(hash.get(1)); // 一度削除されたハッシュは当然ながら修正できない
    
    hash.replace(2, "baka");
    System.out.println(hash.get(2));
    
    
    // 削除
//    hash.remove(1);
//    System.out.println(hash.get(1)); // null
    
    // key達を返還
//    System.out.println(hash.keySet());
    for(int key : hash.keySet()) {
      System.out.println(hash.get(key));
    }
    System.out.println("--------------------------");
//    Set<Integer> keys = hash.keySet();
    // keyでvalueを出力
    
    // valueでkeyを返還
    System.out.println(getKey(hash, "min"));
    
    System.out.println("----------------------------");
    String val = hash.get(2);
    System.out.println(val);
    System.out.println(val.matches("(.*)mat(.*)"));
    
    System.out.println("----------------------------");
    String str = "hello Java!";        
    System.out.println(str.contains("he"));   // true

    
  }
  
  public static <K, V> K getKey(Hashtable<K, V> hash, V value) {
    
    K result =  null;
    for(K key : hash.keySet()) {
      if(hash.get(key).equals(value)) {
        result =  key;
        break;
      }
    }
    
    
    return result;
  }
  
}
