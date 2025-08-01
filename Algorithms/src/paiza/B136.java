package paiza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class B136 {
    public static void main(String[] args) throws IOException {
       BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
       
       
       String[] firstArr = br.readLine().split(" ");
       int[] myPosition = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
       String[] move = br.readLine().split("");
       HashMap<String, int[]> hashMap = new LinkedHashMap<>();
       hashMap.put("F", new int[] {-1, 0});
       hashMap.put("B", new int[] {1, 0});
       hashMap.put("R", new int[] {0, 1});
       hashMap.put("L", new int[] {0, -1});
       
       int[][] classMap = new int[Integer.parseInt(firstArr[1])][Integer.parseInt(firstArr[2])];
       
       
       for(int idx = 0; idx < Integer.parseInt(firstArr[1]); idx++) {
         classMap[idx] = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
       }
       
       
       for(String el : move) {
         System.out.println(classMap[(myPosition[0] - 1) + hashMap.get(el)[0]][(myPosition[1] - 1) + hashMap.get(el)[1]]);
         myPosition[0] +=  hashMap.get(el)[0];
         myPosition[1] += hashMap.get(el)[1];
       }  
    }
}