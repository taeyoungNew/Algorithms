package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class A057_2 {

  static int N;
  static int[][] Block;
  static boolean[][] CheckVisited;
  static int MaxLength = 0;
  static int crrVal;
  static int[] dy = {0, -1, -1, -1, 0, 1, 1, 1};
  static int[] dx = {-1, -1, 0, 1, 1, 1, 0, -1};
  static int answer = 0;

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    N = Integer.parseInt(br.readLine());

    Block = new int[N][N];


    for (int idx = 0; idx < N; idx++) {

      int[] inputs = Arrays.stream(br.readLine().split("")).mapToInt(Integer::parseInt).toArray();
      Block[idx] = inputs;

    }

    crrVal = Block[0][0];

    for (int y = 0; y < Block.length; y++) {
      for (int x = 0; x < Block.length; x++) {

        for (int dir = 0; dir < 8; dir++) {
          // 얘네가 다음 요소
          int ny = y + dy[dir];
          int nx = x + dx[dir];

          if (ny >= 0 && ny < N && nx >= 0 && nx < N) {
            int crr = Block[y][x];
            int next = Block[ny][nx];
            // 연속수열인지 확인하고 아니면 패스
            boolean isSequence = Math.abs(next - crr) == 1 ? true : false;

            if (!isSequence) {
              continue;
            }

            int diff = 0;
            checkSequence(dir, ny, nx, Block[y][x], diff, 1);
          }

        }
      }
    }
    
    System.out.println(answer);

  }

  public static void checkSequence(int dir, int y, int x, int exVal, int diff, int length) {

    int ny = y + dy[dir];
    int nx = x + dx[dir];


    if (ny < 0 || nx < 0 || ny > N || nx > N) {
      answer = Math.max(answer, length);
      return;

    }

    int crrDiff = Block[y][x] - exVal;
    if (diff != 0 && crrDiff != diff) {
      
      answer = Math.max(answer, length);
      return;
    }
    if (Math.abs(crrDiff) != 1) {
      answer = Math.max(answer, length);
      return;
      
    }


    checkSequence(dir, ny, nx, Block[y][x], crrDiff, length + 1);


  }


  // public static void checkSequence(int dir, boolean asc, int y, int x, int nextVal) {
  //
  // int ny = y + dy[dir];
  // int nx = x + dx[dir];
  //
  // if (y < 0 || x < 0 || y > N -1 || x > N - 1) {
  // return;
  //
  // }
  // System.out.print(Block[y][x]);
  //
  // checkSequence(dir, asc, ny, nx, Block[y][x]);
  //
  //
  // }



}
