package Chap01_JavaRecovery.Pr01;

/*

2
3 ABC
5 /HTP

* */

import java.util.Scanner;

public class N2675 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        short num = scan.nextShort();

        byte[]r = new byte[num];
        String[]input = new String[num];

        for(int i=0;i<num;i++){
            r[i]= scan.nextByte();
            input[i] = scan.next();
        }

        for(int i=0;i<num;i++){
            String print = input[i];

            for(int j=0;j<print.length();j++){
                for(int k=0;k<r[i];k++) {
                    System.out.print(print.charAt(j));
                }
            }
            System.out.println();
        }

    }
}
