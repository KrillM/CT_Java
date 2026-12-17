package Chap01_JavaRecovery.I03_String;

/*
6
30 -10 50 20 -10 50
* */

import java.util.Scanner;

public class U08_MaxMin {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();
        int[]y = new int[x];

        for(int i=0;i<y.length;i++){
            y[i]= scan.nextInt();
        }

        int max = y[0];
        int min = y[0];
        int mai = 0;
        int mii = 0;

        for(int i=0;i<y.length;i++){
            if(y[i] >= max){
                if(y[i] > max) {
                    max = y[i];
                    mai = i;
                }
            }
            if(y[i] <= min) {
                if(y[i] < min) {
                    min = y[i];
                    mii = i;
                }
            }
        }

        System.out.println(max);
        System.out.println(min);
        System.out.println(mai);
        System.out.println(mii);
    }
}
