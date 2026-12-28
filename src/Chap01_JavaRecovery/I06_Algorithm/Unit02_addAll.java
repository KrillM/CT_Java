package Chap01_JavaRecovery.I06_Algorithm;

import java.util.Scanner;

public class Unit02_addAll {
    public static void main(String[] args) {
        Scanner scan =  new Scanner(System.in);
        int x = scan.nextInt();
        int num = 0;

        for(int i=1;i<=x;i++){
            num+=i;
        }

        System.out.println(num);
    }
}
