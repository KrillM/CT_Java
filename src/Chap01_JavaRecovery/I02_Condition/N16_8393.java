package Chap01_JavaRecovery.I02_Condition;

import java.util.Scanner;

public class N16_8393 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();
        int num = 1;
        int add = 0;

        while (num < x+1){
            add += num;
            num+=1;
        }

        System.out.println(add);
    }
}
