package Chap01_JavaRecovery.I02_Condition;

import java.util.Scanner;

public class N12_9498 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        byte score = scan.nextByte();

        if(score >= 90 && score <= 100) {
            System.out.println("A");
        }
        else if(score >= 80 && score < 90) {
            System.out.println("B");
        }
        else if(score >= 70 && score < 80) {
            System.out.println("C");
        }
        else if(score >= 60 && score < 70) {
            System.out.println("D");
        }
        else {
            System.out.println("F");
        }
    }
}
