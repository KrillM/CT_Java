package Chap01_JavaRecovery.I02_Condition;

import java.util.Scanner;

public class N19_10951 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        while (scan.hasNextInt()){
            int x = scan.nextInt();
            int y = scan.nextInt();

            System.out.println(x+y);
        }

        scan.close();
    }
}
