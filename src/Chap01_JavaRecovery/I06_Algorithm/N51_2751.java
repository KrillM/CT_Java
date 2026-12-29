package Chap01_JavaRecovery.I06_Algorithm;

/*

5
5
2
3
4
1

10
5
2
3
1
4
2
3
5
1
7

* */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class N51_2751 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int num = Integer.parseInt(br.readLine().trim());
        int[]x = new int[num];

        for(int i=0;i<x.length;i++){
            x[i] = Integer.parseInt(br.readLine().trim());
        }

        Arrays.sort(x);

        for(int i : x){
            sb.append(i).append("\n");
        }

        System.out.println(sb);
    }
}
