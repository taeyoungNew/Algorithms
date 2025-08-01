package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class A073_1 {

  static int N;
  static int[] Nums;

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    N = Integer.parseInt(br.readLine());
    Nums = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
    
    
    
  }

}
