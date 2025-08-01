package search;

public class TwoPointer {


  public static void main(String[] args) {
    int[] arr = {2, 4, 1, 5, 6, 8, 4, 5};
    int sum = 11;

    int point1 = 0;
    int point2 = 0;
    int cnt = 0;
    int pSum =0;


    for (int idx = 0; idx < arr.length; idx++) {
      
      
      for(int idx2 = point1 > point2 ? point2 : point1; idx2 < (point1 < point2 ? point2 : point1); idx2++) {
        
      }
      
      
      
      
      System.out.println(arr[point1] +  arr[point2]);
      System.out.println(arr[point1] + ", " + arr[point2]);
    }
    
    System.out.println(cnt);

  }

}

