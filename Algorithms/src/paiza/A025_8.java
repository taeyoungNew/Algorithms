package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class A025_8 {

  static int N;
  static int Weight;
  static int LimitWeight;
  static int[][] dietDay;

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    int[] firstInput =
        Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

    N = firstInput[0];
    Weight = firstInput[1];
    LimitWeight = firstInput[2];

    dietDay = new int[N][2];
    for (int i = 0; i < N; i++) {
      dietDay[i] = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
    }

    Queue<State> queue = new LinkedList<>();
    queue.add(new State(0, Weight)); // 시작: day 0, 시작 체중

    int count = 0;

    while (!queue.isEmpty()) {
      State curr = queue.poll();

      if (curr.day == N) {
        if (curr.weight <= LimitWeight)
          count++;
        continue;
      }

      int day = curr.day;
      int weight = curr.weight;

      int thin = weight - dietDay[day][0];
      int fat = weight + dietDay[day][1];

      if (thin >= 1)
        queue.add(new State(day + 1, thin));


      if (fat >= 1)
        queue.add(new State(day + 1, fat));
    }

    System.out.println(count);
  }

  static class State {
    int day;
    int weight;

    State(int day, int weight) {
      this.day = day;
      this.weight = weight;
    }
  }
}
//
// import java.io.BufferedReader;
// import java.io.IOException;
// import java.io.InputStreamReader;
// import java.util.Arrays;
// import java.util.LinkedList;
// import java.util.Queue;
//
// public class A025_8 {
//
// static int N; // 일 수
// static int Weight;
// static int LimitWeight;
// static int[][] dietDay;
// static int count = 0;
//
// public static void main(String[] args) throws IOException {
// BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//
//// ArrayList<Integer> arr = new ArrayList<>();
//
// int[] firstInput =
// Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
//
// N = firstInput[0];
// Weight = firstInput[1];
// LimitWeight = firstInput[2];
//
// dietDay = new int[N][2];
//
// for (int i = 0; i < N; i++) {
// dietDay[i] = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
// }
//
// Queue<State> que = new LinkedList<>();
//
// que.add(new State(Weight, 0));
//
// for (int idx = 0; idx < dietDay.length; idx++) {
//
// int queSize = que.size();
// int idx2 = 0;
//
// while (!que.isEmpty()) {
//
// State el = que.poll();
//
// if (el.day == N - 1) {
// if (el.weight <= LimitWeight)
// count++;
// continue;
// }
//
// int thin = el.weight - dietDay[idx][0];
// int fat = el.weight + dietDay[idx][1];
//
// que.add(new State(thin, el.day + 1));
// que.add(new State(fat, el.day + 1));
//
// idx2++;
// }
//
//
// }
//
// System.out.println(count);
//
//
// }
//
// static class State {
// int weight;
// int day;
//
// State(int weight, int day) {
// this.weight = weight;
// this.day = day;
// }
// }
//
// }
