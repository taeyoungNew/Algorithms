package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class B155 {

  static String[][] stamps;
  static int N;
  static int M;

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringBuilder sb = new StringBuilder();

    int[] firstInput =
        Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
    stamps = new String[firstInput[0]][firstInput[2]];

    for (int idx = 0; idx < firstInput[2]; idx++) {

      for (int idx2 = 0; idx2 < firstInput[0]; idx2++) {
        String stampInput = br.readLine();
        stamps[idx][idx2] = stampInput;
      }

    }

    // for (int idx = 0; idx < stamps.length; idx++) {
    //
    // System.out.println(Arrays.toString(stamps[idx]));
    //
    // }

    int[] secondInput =
        Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
    N = secondInput[0];
    M = secondInput[1];

    System.out.println(Arrays.toString(stamps));
    for (int idx = 0; idx < N; idx++) {
      StringBuilder sb2 = new StringBuilder();
      int[] stampInput =
          Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
      for (int el : stampInput) {
        System.out.println(stamps[el]);
        // System.out.println(Arrays.toString(stamps[Integer.parseInt(el)]));
        // for(int idx3 = 0; idx3 < stamps[Integer.parseInt(el)].length; idx3++) {
        // System.out.println(idx3);
        // sb2.append(stamps[Integer.parseInt(el)][idx3]);
        // sb.append(sb2);
        // }
        // sb.append("\n");
      } ;


    }
    // System.out.println(sb);

  }


}
