package Chap01_JavaRecovery.I02_Condition;

import java.util.Scanner;

public class N13_2753 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        short year = scan.nextShort();

        byte yoonyr = 1;
        byte normal = 0;

        if(year%400 == 0){
            System.out.println(yoonyr);
        }
        else if(year%4 == 0 && year%100!=0){
            System.out.println(yoonyr);
        }
        else {
            System.out.println(normal);
        }
    }
}
