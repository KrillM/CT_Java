package Chap01_JavaRecovery.I03_String;

/*

39
40
41
42
43
44
82
83
84
85

* */

import java.util.Arrays;
import java.util.Scanner;

public class N29_3052 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[]x = new int[10];
        int[]y = new int[x.length];

        for(int i=0;i<x.length;i++){
            x[i]= scan.nextInt();
            y[i]= x[i]%42;
        }

        // 중복제거
        int [] print = Arrays.stream(y).distinct().toArray();
        System.out.println(print.length);

    }
}
