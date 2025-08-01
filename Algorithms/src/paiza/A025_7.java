package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class A025_7 {

  static int N; // 일 수
  static int Weight;
  static int LimitWeight;
  static int[][] dietDay;
  static int successCnt = 0;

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

    // Queue에 상태 저장: [몸무게, day]
    Queue<dietStatus> queue = new LinkedList<>();

    queue.add(new dietStatus(0, Weight));

    while (!queue.isEmpty()) {
      dietStatus crrStatus = queue.poll();

      if (crrStatus.day == N) {

        if(crrStatus.weight < LimitWeight) successCnt++;
        continue;
        
      }

      int lose = crrStatus.weight - dietDay[crrStatus.day][0];
      int fat = crrStatus.weight + dietDay[crrStatus.day][1];

      queue.add(new dietStatus(crrStatus.day + 1, lose));
      queue.add(new dietStatus(crrStatus.day + 1, fat));
    }
    
    System.out.println(successCnt);

  }

  static class dietStatus {
    int day;
    int weight;

    public dietStatus(int day, int weight) {
      this.day = day;
      this.weight = weight;
    }
  }
}
