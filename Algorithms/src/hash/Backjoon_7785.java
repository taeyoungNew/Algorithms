package hash;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

public class Backjoon_7785 {

  public static void main(String[] args) throws NumberFormatException, IOException {
    // 4
    // Baha enter
    // Askar enter
    // Baha leave
    // Artem enter

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = null;

    StringBuilder sb = new StringBuilder();
    Map<String, String> map = new LinkedHashMap<>();
    int n = Integer.parseInt(br.readLine());

    for (int idx = 1; idx <= n; idx++) {
      String[] input = br.readLine().split(" ");
      map.put(input[0], input[1]);

    }


    List<String> arr = new ArrayList<>();
    for (String key : map.keySet()) {
      if (!map.get(key).equals("leave"))
        arr.add(key);
    }


    Collections.sort(arr, Collections.reverseOrder());
    for(String el : arr) {
      sb.append(el);
      sb.append("\n");
    }
    System.out.println(sb);

  }

}
