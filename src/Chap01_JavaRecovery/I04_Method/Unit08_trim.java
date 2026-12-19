package Chap01_JavaRecovery.I04_Method;

/*

8
101 102 101 103 102 104 103 105

* */

import java.util.Arrays;
import java.util.Scanner;

public class Unit08_trim {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int inputNum = scan.nextInt();
        int [] x = new int[inputNum];

        for(int i=0;i<inputNum;i++){
            x[i] = scan.nextInt();
        }

        int []y = Arrays.stream(x).distinct().toArray();

        for(int i=0;i<y.length;i++){
            System.out.print(y[i] + " ");
        }
        System.out.println();
        System.out.println("Count: "+y.length);
    }
}
