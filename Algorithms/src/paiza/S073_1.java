package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class S073_1 {

  static int H;
  static int W;
  static int[] Start = new int[2];
  static int[] Goal = new int[2];
  static int[] NY = {0, -1, 0, 1};
  static int[] NX = {-1, 0, 1, 0};
  static String[][] Map;
  static boolean[][] visited;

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

    for (int idx = 0; idx < H; idx++) {
      for (int idx2 = 0; idx2 < W; idx2++) {
        if (Map[idx][idx2].equals("S")) {
          Start[0] = idx;
          Start[1] = idx2;
        } else if (Map[idx][idx2].equals("G")) {
          Goal[0] = idx;
          Goal[1] = idx2;
          break;
        }
      }
    }

    dfs(Start[0], Start[1], 0);
  }


  public static void dfs(int y, int x, int dir) {

    if (y == Goal[0] && x == Goal[1]) {
      System.out.println("골에 도착");
      return;
    }


    if (!visited[y][x]) {

      for (int idx = dir; idx < 4; idx++) {

        int ny = y + NY[idx];
        int nx = x + NX[idx];
        visited[y][x] = true;

        if (ny >= 0 && ny < H && nx >= 0 && nx < W) {
          System.out.print(Map[y][x] + ", ");
          dfs(ny, nx, idx);

        }
        visited[y][x] = false;

      }

    }

    System.out.println();


  }

}
