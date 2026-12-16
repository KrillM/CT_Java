package Chap01_JavaRecovery.I02_Condition;

import java.util.Scanner;

public class U07_triangle {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();
//        int x = 5;

        for(int i=0;i<x;i++){
            for(int j=0;j<x;j++){
                if(j<i){
                    System.out.print("  ");
                }
                else {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }
}
