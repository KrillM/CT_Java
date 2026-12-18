package Chap01_JavaRecovery.I04_Method;

import java.util.Scanner;

public class Unit02_gcdNlcm {
    static int gcd(int a, int b){
        int gcd = 0;

        int aNum = 0;
        int bNum = 0;

        for(int i=1;i<=a;i++){
            if(a%i==0){
                aNum+=1;
            }
        }

        for(int i=1;i<=b;i++){
            if(b%i==0){
                bNum+=1;
            }
        }

        int[]aArr = new int[aNum];
        int[]bArr = new int[bNum];

        int numA = 0;

        for(int i=1;i<=a;i++){
            if(a%i==0){
                aArr[numA] = i;
                numA+=1;
            }
        }

        int numB = 0;

        for(int i=1;i<=b;i++){
            if(b%i==0){
                bArr[numB] = i;
                numB+=1;
            }
        }

        for(int i=0;i<aArr.length;i++){
            for(int j=0;j<bArr.length;j++){
                if(aArr[i]==bArr[j]){
                    gcd = aArr[i];
                }
            }
        }

        return gcd;
    }

    static long lcm(int a, int b){
        int gcd = 0;

        int aNum = 0;
        int bNum = 0;

        for(int i=1;i<=a;i++){
            if(a%i==0){
                aNum+=1;
            }
        }

        for(int i=1;i<=b;i++){
            if(b%i==0){
                bNum+=1;
            }
        }

        int[]aArr = new int[aNum];
        int[]bArr = new int[bNum];

        int numA = 0;

        for(int i=1;i<=a;i++){
            if(a%i==0){
                aArr[numA] = i;
                numA+=1;
            }
        }

        int numB = 0;

        for(int i=1;i<=b;i++){
            if(b%i==0){
                bArr[numB] = i;
                numB+=1;
            }
        }

        for(int i=0;i<aArr.length;i++){
            for(int j=0;j<bArr.length;j++){
                if(aArr[i]==bArr[j]){
                    gcd = aArr[i];
                }
            }
        }

        long lcm = (long)(gcd*(a/gcd)*(b/gcd));

        return lcm;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();
        int y = scan.nextInt();

        System.out.println(gcd(x, y));
        System.out.println(lcm(x, y));
    }
}
