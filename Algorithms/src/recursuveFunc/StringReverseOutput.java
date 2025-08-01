package recursuveFunc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class StringReverseOutput {

  public static void main(String[] args) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    String str = br.readLine();

    reverseOuput(str);


    // TODO 自動生成されたメソッド・スタブ

  }

  public static void reverseOuput(String str) {
    if (str.length() == 0)
      return;
    System.out.println(str.substring(str.length() - 1));
    str = str.substring(0, str.length() - 1);
    reverseOuput(str);
  }

}
