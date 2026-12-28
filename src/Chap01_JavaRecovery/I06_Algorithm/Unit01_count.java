package Chap01_JavaRecovery.I06_Algorithm;

import java.util.Scanner;

public class Unit01_count {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();

        int count = 0;

        for(int i=0;i<n;i++){
            count++;
        }

        System.out.println(count);

        count = 0;

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                count++;
            }
        }

        System.out.println(count);

        count = 0;

        for(int i=n;i>0;i/=2) {
            count++;
        }

        System.out.println(count);
    }
}
