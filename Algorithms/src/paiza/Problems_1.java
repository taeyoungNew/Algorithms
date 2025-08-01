package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Problems_1 {

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    int[] firstInputs =
        Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
    int N = firstInputs[0];
    int M = firstInputs[1];
    Users users = new Users();
    users.setUsersLenth(N);
    
    
    for (int idx = 0; idx < N; idx++) {
      String[] inputs = br.readLine().split(" ");

      User user1 = new User(idx, inputs[0], inputs[1], inputs[2], inputs[3]);
      users.setUsers(idx, user1);

    }
    
    
    for(int idx = 0; idx < M; idx++) {
      
      String[] input = br.readLine().split(" ");
      users.getUser(Integer.parseInt(input[0]) - 1).changeName(input[1]);
      
    }
    
    for(User user : users.getUsers()) {
      user.show();
    }
    

  }

  static class Users {

    User[] users;

    public void setUsersLenth(int length) {
      this.users = new User[length];
    }


    public void setUsers(int idx, User user) {
      users[idx] = user;

    }
    
    public User[] getUsers() {
      return this.users;
    }
    
    public User getUser(int idx) {
      return users[idx];
      
      
    }

  }

  static class User {

    StringBuilder sb = new StringBuilder();
    int num;
    String nickname;
    String old;
    String birth;
    String state;

    public User() {
      // TODO 自動生成されたコンストラクター・スタブ
    }

    public User(int num, String nickname, String old, String birth, String state) {

      this.num = num;
      this.nickname = nickname;
      this.old = old;
      this.birth = birth;
      this.state = state;

    }

    public void changeName(String newName) {
      this.nickname = newName;
    }

    public void show() {
      sb.append(this.nickname + " ").append(this.old + " ").append(this.birth + " ").append(this.state);
      
      System.out.println(sb);
    }


  }

}


