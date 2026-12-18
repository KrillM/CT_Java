package Chap01_JavaRecovery.I04_Method;

import java.util.Scanner;

public class Unit01_hap {

    static int digitSum(int number){
        int x = number;
        int sum = 0;
        while(x>0){
            sum += x%10;
            x/=10;
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        System.out.println(digitSum(num));
    }
}
