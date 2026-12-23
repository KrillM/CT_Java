package Chap01_JavaRecovery.Pr01;

import java.util.Scanner;

public class N1978 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        int[]x = new int[num];
        int cnt = 0;

        for(int i=0;i<x.length;i++){
            x[i]= scan.nextInt();
            int sosu = 0;
            if(x[i]!=1){
                for(int j=1;j<=x[i];j++){
                    if(x[i]%j==0) sosu++;
                }
            }

            if(sosu==2) cnt++;
        }

        System.out.println(cnt);
    }
}
