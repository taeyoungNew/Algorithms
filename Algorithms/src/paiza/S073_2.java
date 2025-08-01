package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class S073_2 {

  static int H;
  static int W;
  static int[] Start = new int[2];
  static int[] Goal = new int[2];
  static int[] NY = {0, -1, 0, 1};
  static int[] NX = {-1, 0, 1, 0};
  static String[][] Map;
  static boolean[][] visited;
  static ArrayList<Integer> sums = new ArrayList<>();

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int[] hWInput = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

    H = hWInput[0];
    W = hWInput[1];
    Map = new String[H][W];
    visited = new boolean[H][W];

    for (int idx = 0; idx < H; idx++) {
      Map[idx] = br.readLine().split("");
    }

    boolean find = false;
    for (int idx = 0; idx < H; idx++) {

      for (int idx2 = 0; idx2 < W; idx2++) {
        if (Map[idx][idx2].equals("S")) {
          Start[0] = idx;
          Start[1] = idx2;
        } else if (Map[idx][idx2].equals("G")) {
          Goal[0] = idx;
          Goal[1] = idx2;
          find = true;
        }
        
        if(find) break;
      }
      if(find) break;
    }

    dfs(Start[0], Start[1], 0, 0);

    System.out.println(Collections.min(sums));
  }


  public static void dfs(int y, int x, int dir, int sum) {

    if (y == Goal[0] && x == Goal[1]) {
      sums.add(sum);
      return;
    }


    if (!visited[y][x]) {

      visited[y][x] = true;
      // 해당 노드에서 모든방향을 탐색해야함
      for (int idx = 0; idx < 4; idx++) {

        int ny = y + NY[idx];
        int nx = x + NX[idx];

        if (ny >= 0 && ny < H && nx >= 0 && nx < W) {

          if (!visited[ny][nx]) {
            if (Character.isDigit(Map[y][x].charAt(0)))
              sum += Integer.parseInt(Map[y][x]);

            dfs(ny, nx, idx, sum);


            if (Character.isDigit(Map[y][x].charAt(0)))
              sum -= Integer.parseInt(Map[y][x]);
          }

        }


      }
    }
    visited[y][x] = false;

  }

}
