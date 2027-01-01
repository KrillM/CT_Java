package Chap02_JanuaryAlgorithm.I01_Array_Sort;

import java.util.Scanner;

public class Unit01_Repeat {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();
        long cnt = 0;

        for(int i=0;i<x;i++){
            cnt++;
        }

        System.out.println(cnt);

        cnt = 0;

//        for(int i=0;i<x;i++){
//            for(int j=0;j<x;j++){
//                cnt++;
//            }
//        }

        long multi = (long)x;

        cnt = multi*multi;

        System.out.println(cnt);

        cnt = 0;

        for(int i=x;i>0;i/=2){
            cnt++;
        }

        System.out.println(cnt);
    }
}
