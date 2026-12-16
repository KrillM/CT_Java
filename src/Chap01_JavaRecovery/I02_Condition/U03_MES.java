package Chap01_JavaRecovery.I02_Condition;

import java.util.Scanner;

public class U03_MES {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double length = scan.nextDouble();
        double weight = scan.nextDouble();
        byte appearance = scan.nextByte();

        byte reworkNum = 0;

        if(length < 98 || length > 102) reworkNum +=1;
        if(weight < 49 || weight > 51) reworkNum +=1;
        if(appearance == 0) reworkNum +=1;

        if(reworkNum >= 2){
            System.out.println("FAIL");
        }
        else if(reworkNum == 1){
            System.out.println("REWORK");
        }
        else {
            System.out.println("PASS");
        }
    }
}
