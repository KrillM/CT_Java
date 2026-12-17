package Chap01_JavaRecovery.I03_String;

/*

5
1 2 4 8 16

*/

import java.util.Scanner;

public class N30_1546 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        short num = scan.nextShort();
        byte[]x = new byte[num];
        double[]n = new double[x.length];

        for(int i=0;i<x.length;i++){
            x[i]= scan.nextByte();
        }

        double max = x[0];

        for(int i=0;i<x.length;i++){
            if(x[i] > max){
                max = x[i];
            }
        }

        for(int i=0;i<x.length;i++){
            n[i] = x[i]/max*100;
        }

        double total = 0.0;

        for(int i=0;i<n.length;i++){
            total+=n[i];
        }

        System.out.println(total/num);

    }
}
