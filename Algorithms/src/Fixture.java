import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Fixture {


  public static void main(String[] args) throws IOException {

    int a;
    int b;
    int cnt = 0;

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int n = Integer.parseInt(br.readLine());
    a = Integer.parseInt(br.readLine());
    b = Integer.parseInt(br.readLine());

    int result = dfs(n, a, b, cnt);

    System.out.println(result);

  }

  // N을 반으로 갈랐을때 A와 B가 떨어져있다면 거기서부터 카운트를 스타트
  public static int dfs(int n, int a, int b, int answer) {

    System.out.println(a + ", " + b);
    if (n / 2 == 1) {
      return answer + 1;
    } ;
    n = n / 2;

    if (a > n && b <= n || a <= n && b > n) {
      a = a % 2 == 0 ? a / 2 : (a + 1) / 2;
      b = b % 2 == 0 ? b / 2 : (b + 1) / 2;
      answer++;
    }
    if (a > n && b > n) {
      a = a - n;
      b = b - n;
    }

    return dfs(n, a, b, answer);

  }

}
