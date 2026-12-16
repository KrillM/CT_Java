package Chap01_JavaRecovery.I02_Condition;

import java.util.Scanner;

public class N14_2739 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();

        for(int i=1;i<10;i++){
            System.out.println(x +" * "+i+" = "+(x*i));
        }
    }
}
