package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class B143_1 {

  static int[] Users;
  static int GameCnt;

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    int[] firstIn = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();


    Users = new int[firstIn[0]];
    GameCnt = firstIn[1];

    HashMap<String, Integer> hashMap = new HashMap<>();

    for (int idx = 0; idx < Users.length; idx++) {

      hashMap.put(Integer.toString(idx + 1), 1);

    }


    for (int idx = 0; idx < GameCnt; idx++) {
      String[] jankeng = br.readLine().split(" ");

      String winner = jankeng[0];
      String loser = jankeng[1];

      int winnerLen = hashMap.getOrDefault(winner, 1);
      int loserLen = hashMap.getOrDefault(loser, 1);

      hashMap.put(winner, winnerLen + loserLen);
      hashMap.remove(loser);


    }



    int maxValue = hashMap.values().stream().max(Integer::compareTo).orElse(Integer.MIN_VALUE);


    List<String> maxKeys = hashMap.entrySet().stream().filter(entry -> entry.getValue() == maxValue)
        .map(Map.Entry::getKey).sorted(Comparator.comparingInt(Integer::parseInt)) // 숫자 오름차순
        .collect(Collectors.toList());


    StringBuilder sb = new StringBuilder();


    for (int idx = 0; idx < maxKeys.size(); idx++) {
      sb.append(maxKeys.get(idx));
      if (idx != maxKeys.size() - 1) {
        sb.append("\n");
      }

    }


    System.out.println(sb);

  }
}
