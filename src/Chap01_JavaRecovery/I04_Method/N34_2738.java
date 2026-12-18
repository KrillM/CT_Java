package Chap01_JavaRecovery.I04_Method;

/*
3 3
1 1 1
2 2 2
0 1 0
3 3 3
4 4 4
5 5 100
* */

import java.util.Scanner;

public class N34_2738 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();
        int y = scan.nextInt();

        int[][]x1= new int[x][y];
        int[][]x2= new int[x][y];
        int[][]result = new int[x][y];

        for(int i=0;i<x1.length;i++){
            for(int j=0;j<x1[i].length;j++){
                x1[i][j] = scan.nextInt();
            }
        }

        for(int i=0;i<x2.length;i++){
            for(int j=0;j<x2[i].length;j++){
                x2[i][j] = scan.nextInt();
            }
        }

        for(int i=0;i<result.length;i++){
            for(int j=0;j<result[i].length;j++){
                result[i][j] = x1[i][j] + x2[i][j];
            }
        }

        for(int i=0;i<result.length;i++){
            for(int j=0;j<result[i].length;j++){
                System.out.print(result[i][j]+" ");
            }
            System.out.println();
        }

    }
}
