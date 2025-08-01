package hash;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class BaeckJunNumCard2 {

  public static void main(String[] args) {
    
    

    // 숫자 카드는 정수 하나가 적혀져 있는 카드이다. 상근이는 숫자 카드 N개를 가지고 있다.
    // 정수 M개가 주어졌을 때, 이 수가 적혀있는 숫자 카드를 상근이가 몇 개 가지고 있는지 구하는 프로그램을 작성하시오.
    int[] inputCards = {10, 9, -5, 2, 3, 4, 5, -10};
    int[] sangeunCards = {6, 3, 2, 10, 10, 10, -10, -10, 7, 3};
    
     Map<Integer, Integer> map = new LinkedHashMap<>();
     
     for(int el : inputCards) {
       map.put(el, 0);
     }
     
     for(int el : sangeunCards) {
       if(map.containsKey(el)) map.put(el, map.getOrDefault(el, 0) + 1);
     }
     
    

     ArrayList<Integer> arr = new ArrayList<Integer>(map.values());
     System.out.println(arr);
  }


}
