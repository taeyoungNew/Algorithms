package kakao;

import java.util.ArrayList;
import java.util.Arrays;

public class Cache1_2 {

  public static void main(String[] args) {
    int answer = 0;
    // int N = 3;
    // String[] cities =
    // {"Jeju", "Pangyo", "Seoul", "NewYork", "LA", "Jeju", "Pangyo", "Seoul", "NewYork", "LA"};

    // int N = 3;
    // String[] cities =
    // {"Jeju", "Pangyo", "Seoul", "Jeju", "Pangyo", "Seoul", "Jeju", "Pangyo", "Seoul"};

    int N = 3;
    String[] cities = {"1", "2", "1", "3", "4", "1", "5", "4"};

    cities = Arrays.stream(cities).map(String::toUpperCase).toArray(String[]::new);

    System.out.println(Arrays.toString(cities));


    if (N == 0) {
      answer = cities.length * 5;

    } else {
      ArrayList<String> cache = new ArrayList<>();

      for (int idx = 0; idx < cities.length; idx++) {

        if (cache.contains(cities[idx])) {
          int cityIndex = cache.indexOf(cities[idx]);
          cache.add(0, cities[idx]);
          cache.remove(cityIndex + 1);
          answer += 1;
        } else {

          if (cache.size() >= N)
            cache.remove(cache.size() - 1);

          cache.add(0, cities[idx]);
          answer += 5;
        }
        System.out.println(cache);
      }
    }



    System.out.println(answer);
  }

}

//// cache에 입력받은 도시이름이 있으면
// if (cache.contains(cities[idx])) {
// int cityIndex = cache.indexOf(cities[idx]);
// String temp = cache.get(0);
// cache.set(0, cities[idx]);
// cache.set(cityIndex, temp);
// answer += 1;
// } else {
// // cache에 입력받은 도시이름이 없으면
// if (cache.size() >= N) {
// for (int idx2 = 0; idx2 < cache.size() - 1; idx2++) {
// String tmep = cache.get(idx2 + 1);
// cache.set(idx2, tmep);
// if (idx2 + 1 == cache.size() - 1) {
// cache.set(idx2 + 1, cities[idx]);
// }
// }
// } else {
// cache.add(cities[idx]);
// }
// answer += 5;
//
// }
// System.out.println(cache);
