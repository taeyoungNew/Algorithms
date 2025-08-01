package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class S073_3 {

  static int H;
  static int W;
  static int[] Start = new int[2];
  static int[] Goal = new int[2];
  static int[] NY = {0, -1, 0, 1};
  static int[] NX = {-1, 0, 1, 0};
  static String[][] Map;
  static int[][] dist;

  static class Node {
    int y, x, sum;

    Node(int y, int x, int sum) {
      this.y = y;
      this.x = x;
      this.sum = sum;
    }
  }

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int[] hWInput = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

    H = hWInput[0];
    W = hWInput[1];
    Map = new String[H][W];
    dist = new int[H][W];

    for (int idx = 0; idx < H; idx++) {
      Map[idx] = br.readLine().split("");
      Arrays.fill(dist[idx], Integer.MAX_VALUE);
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

        if (find)
          break;
      }
      if (find)
        break;
    }

    bfs();

    System.out.println(dist[Goal[0]][Goal[1]]);
  }

  public static void bfs() {
    Queue<Node> que = new LinkedList<Node>();
    que.add(new Node(Start[0], Start[1], 0));
    dist[Start[0]][Start[1]] = 0;

    while (!que.isEmpty()) {

      Node crrNode = que.poll();

      for (int dir = 0; dir < 4; dir++) {

        int ny = crrNode.y + NY[dir];
        int nx = crrNode.x + NX[dir];

        if (ny < 0 || ny >= H || nx < 0 || nx >= W)
          continue;

        int weight = 0;
        String val = Map[ny][nx];

        if (!Map[ny][nx].equals("G") && Character.isDigit(val.charAt(0))) {
          weight = Integer.parseInt(val);
        }

        int newSum = crrNode.sum + weight;

        // 최소 경로로만 갱신
        if (dist[ny][nx] > newSum) {
          dist[ny][nx] = newSum;
          que.add(new Node(ny, nx, newSum));
        }


      }

    }
  }


}
