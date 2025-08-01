package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class B095_1 {

  static int answer = 0;
  static int N;
  static int M;
  // 음정
  static long[] arr;
  static int[] singer;
  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int[] inputs = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
    
    N = inputs[0];
    M = inputs[1];

    arr = new long[M];
    singer = new int[N];
    
    for(int idx = 0; idx < N; idx++) {
      singer[idx] = 100;
    }
    
    for(int idx = 0; idx < M; idx++) {
      arr[idx] = (Integer.parseInt(br.readLine()));
    }

    
    int peple = 0;
    int hrIdx = 0;
    
    for(int idx = 0; idx < M * N; idx++) {
      
      long diff =  Math.abs(arr[hrIdx] - Integer.parseInt(br.readLine())) ;
      
      if(diff > 5 && diff <= 10 ) {
        checkSing(1, peple);
      } else if(diff > 10 && diff <= 20) {
        checkSing(2, peple);
      } else if(diff > 20 && diff <= 30) {
        checkSing(3, peple);
      } else if(diff > 30) {
        checkSing(5, peple);
      }
      
      hrIdx++;
      if(hrIdx == M) {
        
        hrIdx = 0; 
        peple++;
      }
    }
//    System.out.println();
    br.readLine();
    answer = Arrays.stream(singer).max().orElse(0);
    System.out.println(answer);
  }
  
  public static void checkSing(int diff, int idx) {
    
    if(singer[idx] == 0) {
      
      return;
    
    }
    singer[idx] = singer[idx] - diff;
  }

}

