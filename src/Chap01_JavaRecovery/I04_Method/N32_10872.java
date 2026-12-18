package Chap01_JavaRecovery.I04_Method;

// 팩토리얼 : 10일 때 1부터 10까지 전부 곱한 값

import java.util.Scanner;

public class N32_10872 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        byte x = scan.nextByte();

        if(x==0){
            System.out.println(1);
            return;
        }

        byte[]a = new byte[x];

        for(byte i=0;i<a.length;i++){
            a[i] = (byte) (i+1);
        }

        int multi = 1;

        for(byte i=0;i<a.length;i++){
            multi *= (int) a[i];
        }


        System.out.println(multi);

    }
}
