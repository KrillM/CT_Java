package Chap01_JavaRecovery.I02_Condition;

import java.util.Scanner;

public class N18_2439 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();

        for(int i=0;i<x;i++){

            for(int j=0;j<x;j++){
                if(i+j<x-1){
                    System.out.print(" ");
                }
                else {
                    System.out.print("*");
                }
            }

            System.out.println();
        }
    }
}
