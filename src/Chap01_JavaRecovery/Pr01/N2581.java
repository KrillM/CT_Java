package Chap01_JavaRecovery.Pr01;

import java.util.Scanner;

public class N2581 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int m = scan.nextInt();
        int n = scan.nextInt();
        int total = 0;
        int min = 0;

        for(int i=m;i<=n;i++){
            int sosu = 0;
            if(i!=1){
                for(int j=1;j<=i;j++){
                    if(i%j==0) sosu++;
                }
            }
            if(sosu==2) {
                total +=i;
            };
        }

        for(int i=m;i<=n;i++){
            int sosu = 0;
            if(i!=1){
                for(int j=1;j<=i;j++){
                    if(i%j==0) sosu++;
                }
            }
            if(sosu==2) {
                min =i;
                break;
            };
        }

        if(total==0){
            System.out.println(-1);
        }
        else {
            System.out.println(total);
            System.out.println(min);
        }

    }
}
