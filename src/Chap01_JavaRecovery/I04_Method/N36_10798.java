package Chap01_JavaRecovery.I04_Method;

/*

AABCDD
afzz
09121
a8EWg6
P5h3kx

* */

import java.util.Scanner;

public class N36_10798 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = 5;
        String[]words = new String[num];

        for(int i=0;i<words.length;i++){
            words[i]=scan.next();
        }

        int colMax = words[0].length();

        for(int i=0;i< words.length;i++){
            if(colMax < words[i].length()){
                colMax = words[i].length();
            }
        }

        char[][]x = new char[num][colMax];

        for(int i=0;i<x.length;i++){
            for(int j=0;j<words[i].length();j++){
                x[i][j] = words[i].charAt(j);
            }
        }

        String print = "";

        for(int i=0;i<colMax;i++){
            for(int j=0;j<num;j++){
                // char null 여부 확인법
                if(x[j][i] != '\0') {
                    print += x[j][i];
                }
            }
        }

        System.out.println(print);

    }
}
