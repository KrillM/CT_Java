package Chap01_JavaRecovery.I03_String;

/*
5
10 20 30 40 50
* */

import java.util.Scanner;

public class U07_reverse {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        short x = scan.nextShort();
        int[]arr = new int[x];

        for(int i=0;i<arr.length;i++){
            arr[i] = scan.nextInt();
        }

        for(int i=arr.length-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
    }
}
