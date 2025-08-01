package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class A025_9 {

  static int N; // 일 수
  static int Weight;
  static int LimitWeight;
  static int[][] dietDay;
  static int successCnt = 0;

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    int[] firstInput = Arrays.stream(br.readLine().split(" "))
        .mapToInt(Integer::parseInt).toArray();

    N = firstInput[0];
    Weight = firstInput[1];
    LimitWeight = firstInput[2];

    dietDay = new int[N][2];

    for (int i = 0; i < N; i++) {
      dietDay[i] = Arrays.stream(br.readLine().split(" "))
          .mapToInt(Integer::parseInt).toArray();
    }

    Queue<State> queue = new LinkedList<>();
    queue.add(new State(Weight, 0));

    while (!queue.isEmpty()) {
      State curr = queue.poll();

      if (curr.day == N) {
        if (curr.weight <= LimitWeight) {
          successCnt++;
        }
        continue;
      }

      int lose = curr.weight - dietDay[curr.day][0];
      int gain = curr.weight + dietDay[curr.day][1];

      queue.add(new State(lose, curr.day + 1));
      queue.add(new State(gain, curr.day + 1));
    }

    System.out.println(successCnt);
  }

  static class State {
    int weight;
    int day;

    State(int weight, int day) {
      this.weight = weight;
      this.day = day;
    }
  }
}
