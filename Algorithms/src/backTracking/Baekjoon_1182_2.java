package backTracking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Baekjoon_1182_2 {

  static int answer = 0;
  static int N;
  static int target = 0;
  static int[] inputArr;
  static boolean[] visited;
  static int sum = 0;

  public static void main(String[] args) throws IOException {
    
    // 모든 조합을 더해봐야한다. 
    // 단 타겟보다 sum이 커지면 리턴 
    // 연속수열 부분수열 조합의 갯수도 N까지 
    // 그럼 depth를 1부터 N까지 하나씩 증가시키면서 모든 조합을 더해본다.
    // 단 조합을 한 요소는 중복으로 사용하지않는다. 

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    String[] inputs = br.readLine().split(" ");

    N = Integer.parseInt(inputs[0]);
    target = Integer.parseInt(inputs[1]);
    visited = new boolean[N];
    
    inputArr = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

    
    
    System.out.println(answer);

  }

  // 1 <= depth <= N
  // 증가하는 depth가 있어야겠고 또 
  public static void sumSubArr(int depth, int sum, ) {

  }

}
