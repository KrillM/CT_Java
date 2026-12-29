package Chap01_JavaRecovery.I06_Algorithm;

/*

5
5 1 4 2 8

* */

import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class Unit03_Sort {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        int []x = new int[num];

        for(int i=0;i<x.length;i++){
            x[i] = scan.nextInt();
        }

        int swap = 0;

        for(int i=0;i<x.length;i++){
            for(int j=0;j<i;j++){
                int temp = x[i];

                if(x[i]<x[j]){
                    x[i] = x[j];
                    x[j] = temp;
                    swap++;
                }
            }
        }

        for(int i=0;i<x.length;i++){
            System.out.print(x[i] + " ");
        }
        System.out.println("\r\nSwap: "+swap);

    }
}
