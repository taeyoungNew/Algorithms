package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class A067_1 {

  static int HollCnt;
  static int BallCnt;
  static int[][] Holls;
  static ArrayList<int[]> Balls = new ArrayList<>();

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

    Set<String> hollSet = new HashSet<>();
    for (int[] holl : Holls) {
      hollSet.add(holl[0] + "," + holl[1]);
    }
    
    
    for (int idx = 0; idx < BallCnt; idx++) {
      Balls.add(idx, Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray());
    }

    move = br.readLine().split("");

    for (int idx = 0; idx < move.length; idx++) {
      
      ArrayList<int[]> newBalls = new ArrayList<>();
      
      for (int idx2 = 0; idx2 < Balls.size(); idx2++) {

        Balls.get(idx2)[0] = Balls.get(idx2)[0] + moveMap.get(move[idx])[0];
        Balls.get(idx2)[1] = Balls.get(idx2)[1] + moveMap.get(move[idx])[1];
        
        int[] currentBall = Balls.get(idx2);
        boolean isInHoll = Arrays.stream(Holls).anyMatch(el -> Arrays.equals(el, currentBall));
        if(isInHoll) {
          answer++;
          
        } else {
          newBalls.add(currentBall);
        }
      }
      Balls = newBalls;
    }

    System.out.println(answer);

  }

}
