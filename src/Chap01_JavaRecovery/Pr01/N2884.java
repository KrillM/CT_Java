package Chap01_JavaRecovery.Pr01;

import java.util.Scanner;

public class N2884 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        byte h = scan.nextByte();
        byte m = scan.nextByte();

        byte am = (m-=45);

        if(am < 0){
            am = (byte)(60 + am);
            h-=1;

            if(h<0){
                h=(byte)23;
            }
        }

        System.out.println(h +" " +am);

    }
}
