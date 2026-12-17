package Chap01_JavaRecovery.I03_String;

/*

3
29
38
12
57
74
40
85
61

* */

import java.util.Scanner;

public class N28_2562 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[]x = new int[9];

        for(int i=0;i<x.length;i++){
            x[i]= scan.nextInt();
        }

        int max = x[0];
        int idx = 1;

        for(int i=0;i<x.length;i++){
            if(x[i] > max) {
                max = x[i];
                idx = i+1;
            }
        }

        System.out.println(max);
        System.out.println(idx);
    }
}
