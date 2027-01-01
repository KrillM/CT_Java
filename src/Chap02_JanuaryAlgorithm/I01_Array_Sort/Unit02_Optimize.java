package Chap02_JanuaryAlgorithm.I01_Array_Sort;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Unit02_Optimize {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int x = Integer.parseInt(br.readLine().trim());
        long cnt = 0;

//        for(int i=0;i<x;i++){
//            for(long j=1;j<=x;j*=2){
//                cnt++;
//            }
//        }

        for(long j=1;j<=x;j*=2){
            cnt++;
        }

        cnt = cnt*x;

        System.out.println(cnt);
    }
}
