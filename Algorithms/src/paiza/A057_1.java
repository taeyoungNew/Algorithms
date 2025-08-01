package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class A057_1 {

  static int N;
  static int[][] Block;
  static boolean[][] CheckVisited;
  static int MaxLength = 0;
  static int crrVal;
  static int[] dy = {0, -1, -1, -1, 0, 1, 1, 1};
  static int[] dx = {-1, -1, 0, 1, 1, 1, 0, -1};

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    N = Integer.parseInt(br.readLine());

    Block = new int[N][N];
    CheckVisited = new boolean[N][N];


    for (int idx = 0; idx < N; idx++) {

      int[] inputs = Arrays.stream(br.readLine().split("")).mapToInt(Integer::parseInt).toArray();
      Block[idx] = inputs;

    }

    crrVal = Block[0][0];



    for (int y = 0; y < N; y++) {

      for (int x = 0; x < N; x++) {

        for (int dir = 0; dir < 8; dir++) {
          
          if (x >= 0 && x < N && y >= 0 && y < N) {
            // 얘네가 다음 요소
            int ny = y + dy[dir];
            int nx = x + dx[dir];
            
            
            if (ny >= 0 && ny < N && nx >= 0 && nx < N) {
              int crrEl = Block[y][x];
              int nextEl = Block[ny][nx];
             
              
              
            }

          }
          
          System.out.println();
        }
      }
    }


  }

  public static void dfs(int y, int x, int depth, int dir, int exEl, int crrEl) {

    if (depth == N)
      return;


//    int crrEl = Block[y][x];
    // dfs를 돌렸을때 현재 요소에서 모든방향을 돌린다음에
    // 끝나면 다음 요소에서 모든방향을 돌려야함 그런데 중복된 경로는 피하고
    // 먼저 구현할건 현재 요소에서 모든 방향을 재귀로 돌리기
    // 끝난다음 다음요소로 넘기기




    if (x >= 0 && x < N && y >= 0 && y < N) {
      // 얘네가 다음 요소
      int ny = y + dy[dir];
      int nx = x + dx[dir];
      
      if (ny >= 0 && ny < N && nx >= 0 && nx < N) {
//        dfs(ny, nx, depth + 1, dir, crrEl);

        
      }

    }


  }



}
