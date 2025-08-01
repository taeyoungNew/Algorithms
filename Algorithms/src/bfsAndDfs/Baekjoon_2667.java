package bfsAndDfs;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Stack;

public class Baekjoon_2667 {

  static int[][] map;
  static boolean[][] visited;
  static int[][] crrNode = new int[1][1];
  static int groupNum;
  static int totalGroupNum = 0;
  static Stack<int[]> stack = new Stack<>();

  public static void main(String[] args) throws NumberFormatException, IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    int N = Integer.parseInt(br.readLine());

    visited = new boolean[N][N];

    map = new int[N][N];

    for (int idx = 0; idx < N; idx++) {
      int[] nodes = Arrays.stream(br.readLine().split("")).mapToInt(Integer::parseInt).toArray();
      map[idx] = nodes;

    }

    for (int idx = 0; idx < map.length; idx++) {
      for (int idx2 = 0; idx2 < map[idx].length; idx2++) {
        if(map[idx][idx2] == 1) {
          int[] startPosition = {idx, idx2};
          stack.add(startPosition);
//          break;
        }
        
      }
//      if(!stack.isEmpty()) break;
    }
    System.out.println(!stack.isEmpty());
    while (!stack.isEmpty()) {

      int[] crrPosition = stack.pop();
      
      System.out.println(Arrays.toString(crrPosition));


    }
  }


}
