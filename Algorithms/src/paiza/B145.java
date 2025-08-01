package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class B145 {

  static int N;
  static int K;
  static int[] inputsBingo;
  static int[][] myBingo;
  static int answer;
  static boolean[][] visited;

  public static void main(String[] args) throws IOException {
    
    // 3 8
    // 13 3 9
    // 8 0 2
    // 16 17 15
    // 7 14 9 10 3 13 16 8
    
    
    // 5 8
    // 7 6 15 32 41
    // 29 5 48 3 43
    // 26 13 0 1 18
    // 2 17 49 8 40
    // 11 50 36 22 27
    // 3 21 16 41 11 40 34 17
    

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    int[] NKInput = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
    N = NKInput[0];
    K = NKInput[1];

    visited = new boolean[N][N];
    myBingo = new int[N][N];

    visited[N / 2][N / 2] = true;

    for (int idx = 0; idx < N; idx++) {

      int[] inputs = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

      for (int idx2 = 0; idx2 < inputs.length; idx2++) {

        myBingo[idx][idx2] = inputs[idx2];

      }

    }
    
    
    inputsBingo = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

    for(int idx = 0; idx < inputsBingo.length; idx++) {
      
      bingoCheck(inputsBingo[idx]);
      
    }
    
    cntAnswer();
    
    System.out.println(answer);

  }
  
  // 얼마나 빙고를 맞췄는지
  public static void bingoCheck(int param) {
    
    for(int idx1 = 0; idx1 < N; idx1++) {
      for(int idx2 = 0; idx2 < N; idx2++) {
        if(myBingo[idx1][idx2] == param) visited[idx1][idx2] = true;
      }
    }
    
    
  }
  
  public static void cntAnswer() {
    
    // 가로구하기
    for(boolean[] row : visited)  {
      
      boolean hasFalse = false;
      for(boolean val : row) {
         if(!val) {
           hasFalse = true;
           break;
         }
       }
      if(hasFalse) continue;
      answer++;
    }
     
    // 세로구하기
    for(int idx = 0; idx < N; idx++) {
      
      boolean hasFalse = false;
      for(int idx2 = 0; idx2 < N; idx2++) {
        
        if(!visited[idx2][idx]) {
          hasFalse = true;
          break;
        }
      }
      if(hasFalse) continue;
      answer++;
      
    }
      
    boolean hasFalse1 = false;
    
    // 대각선구하기
    for(int idx = 0; idx < N; idx++) {

      if(!visited[idx][idx]) {
        hasFalse1 = true;
      }
      

    }
    
    if(!hasFalse1) answer++;
    
    boolean hasFalse2 = false;
    int idx2 = 0;
    for(int idx = N - 1; idx >= 0; idx--) {
      
      if(!visited[idx][idx2]) {
        hasFalse2 = true;
      }
      idx2++;
    }
    

    if(!hasFalse2) answer++;
    
  }
  
}


//// 얼마나 빙고를 맞췄는지
//public static void bingoCheck(int[][] param) {
//  
//  
//  // 가로
//  for(int idx = 0; idx < param.length; idx++) {
//    if(Arrays.asList(param[idx]).contains(false)) break;
//    answer++;
//  }
//  
//  
//  // 세로
//  for(int idx = 0; idx < param.length; idx++) {
//    
//    for(int idx2 = idx; idx2 < param.length; idx2++) {
//      
//      System.out.println(param[idx2][idx2]);
//      
//    }
//    
//  }
//  
//  // 대각선
//  
//  
//}
