package Chap01_JavaRecovery.I02_Condition;

import java.util.Scanner;

public class N15_10950 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();

        while (num > 0){
            int x = scan.nextInt();
            int y = scan.nextInt();
            System.out.println(x+y);
            num--;
        }
    }
}
