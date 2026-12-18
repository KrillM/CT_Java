package Chap01_JavaRecovery.I04_Method;

import java.util.Scanner;

public class N31_15596 {


    // 이 메서드만 제출
    static long sum(int[] a){
        long ans = 0;

        for(int i=0;i<a.length;i++){
            ans += (long)a[i];
        }

        return ans;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        int [] x = new int[num];

        for(int i=0;i<x.length;i++){
            x[i]= scan.nextInt();
        }

        System.out.println(sum(x));
    }
}
