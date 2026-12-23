package Chap01_JavaRecovery.Pr01;

import java.util.Scanner;

public class N9063 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();

        int[][]x = new int[num][2];

        for(int i=0;i<x.length;i++){
            for(int j=0;j<x[i].length;j++){
                x[i][j] = scan.nextInt();
            }
        }

        int maxWidth = x[0][0];
        int minWidth = x[0][0];
        int maxHeight = x[0][1];
        int minHeight = x[0][1];

        for(int i=0;i<x.length;i++){
            if(maxWidth < x[i][0]){
                maxWidth = x[i][0];
            }

            if(maxHeight < x[i][1]){
                maxHeight = x[i][1];
            }

            if(minWidth > x[i][0]){
                minWidth = x[i][0];
            }

            if(minHeight > x[i][1]){
                minHeight = x[i][1];
            }
        }

        System.out.println((maxHeight-minHeight)*(maxWidth-minWidth));
    }
}
