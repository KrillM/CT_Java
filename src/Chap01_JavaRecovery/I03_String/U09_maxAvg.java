package Chap01_JavaRecovery.I03_String;

/*
5
80 100 120 90 110
* */

import java.util.Scanner;

public class U09_maxAvg {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();
        int[]y = new int[x];

        double total = 0.0;
        double avg = 0.0;

        for(int i=0;i<y.length;i++){
            y[i] = scan.nextInt();
            total += y[i];
        }

        avg = total / y.length;

        StringBuilder sb =  new StringBuilder();

        int cnt = 0;

        for(int i=0;i<y.length;i++){
            if(y[i] >= avg){
                cnt++;
                sb.append(i+1);
                sb.append(" ");
            }
        }

        System.out.printf("Average: %.2f%n", avg);
        System.out.println("Count: "+cnt);
        System.out.println("Days: "+sb);
    }
}
