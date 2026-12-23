package Chap01_JavaRecovery.Pr01;

import java.util.Scanner;

public class N2525 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int h = scan.nextInt();
        int m = scan.nextInt();
        int c = scan.nextInt();

        m = (m+c);

        if(m>=60){
            h = (h + (m/60));
            m = (m%60);

            if(h>23){
                h%=24;
            }
        }

        System.out.println(h+" "+m);
    }
}
