package Chap01_JavaRecovery.I03_String;

/*
11
1 4 1 2 4 2 4 2 3 4 4
2
* */

import java.util.Scanner;

public class N26_10807 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        byte x = scan.nextByte();
        byte [] a =  new byte[x];

        for(byte i=0;i<a.length;i++){
            a[i]= scan.nextByte();
        }

        byte p = scan.nextByte();
        byte cnt = 0;

        for(int i=0;i<a.length;i++){
            if(a[i]==p) cnt++;
        }

        System.out.println(cnt);
    }
}
