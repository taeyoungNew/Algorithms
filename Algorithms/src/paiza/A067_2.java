package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class A067_2 {

  static int HollCnt;
  static int BallCnt;
  static int[][] Holls;
  static ArrayList<int[]> Balls = new ArrayList<>();
  
  static long pack(int x, int y) {
    return ((long)x + 100_000_000L) * 200_000_001L + (y + 100_000_000L);
  }

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int answer = 0;
    int[] firstInput =
        Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
    HollCnt = firstInput[0];
    BallCnt = firstInput[1];

    Holls = new int[firstInput[0]][2];
    String[] move;

    HashMap<String, Integer[]> moveMap = new HashMap<>();

    moveMap.put("R", new Integer[] {1, 0});
    moveMap.put("L", new Integer[] {-1, 0});
    moveMap.put("U", new Integer[] {0, 1});
    moveMap.put("D", new Integer[] {0, -1});


    for (int idx = 0; idx < HollCnt; idx++) {
      Holls[idx] = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
    }

    Set<Long> hollSet = new HashSet<>();
    for (int[] h : Holls) {
      hollSet.add(pack(h[0], h[1]));
    }
    
    for (int idx = 0; idx < BallCnt; idx++) {
      Balls.add(idx, Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray());
    }

    move = br.readLine().split("");

    for(String dir : move) {
      
      Integer[] delta = moveMap.get(dir);
      ArrayList<int[]> newBalls = new ArrayList<>();
      
      for(int[] ball : Balls) {
        
        ball[0] += delta[0];
        ball[1] += delta[1];
        
        
        if (hollSet.contains(pack(ball[0], ball[1]))) {
          answer++;
        } else {
          newBalls.add(ball);
        }
      }
      Balls = newBalls;
    }

    System.out.println(answer);

  }

}
