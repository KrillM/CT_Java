package Chap01_JavaRecovery.I02_Condition;

import java.util.Scanner;

public class U02_Calculator {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int x = scan.nextShort();
        int y = scan.nextShort();
        char c = scan.next().charAt(0);

        switch (c){
            case '+':
                System.out.println(x+y);
                break;
            case '-':
                System.out.println(x-y);
                break;
            case '*':
                System.out.println(x*y);
                break;
            case '/':
                if(y != 0){
                    System.out.println(x/y);
                }
                else {
                    System.out.println("Error");
                }
                break;
            case '%':
                if(y != 0){
                    System.out.println(x%y);
                }
                else {
                    System.out.println("Error");
                }
                break;
            default:
                System.out.println("Invalid");
                break;

        }
    }
}
