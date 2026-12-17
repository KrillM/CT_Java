package Chap01_JavaRecovery.I03_String;

/*
5
20 10 35 30 7
* */

import java.util.Scanner;

public class N27_10818 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();
        int[]y = new int[x];

        for(int i=0;i<y.length;i++){
            y[i]= scan.nextInt();
        }

        int max = y[0];
        int min = y[0];

        for(int i=0;i<y.length;i++){
            if(y[i] > max) {
                max = y[i];
            }
            if(y[i] < min) {
                min = y[i];
            }
        }

        System.out.println(min+" "+max);
    }
}
