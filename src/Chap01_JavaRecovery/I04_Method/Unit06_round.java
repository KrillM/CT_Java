package Chap01_JavaRecovery.I04_Method;

/*

2 3
1 2 3
4 5 6

3 3
1 2 3
4 5 6
7 8 9

* */

import java.util.Scanner;

public class Unit06_round {

    static int [][] rotate(int[][]matrix){
        int row = matrix[0].length;
        int col = matrix.length;

        int [][]x = new int[row][col];

        for(int i=0;i<x.length;i++){
            int colRow = col-1;
            for(int j=0;j<x[i].length;j++){
                x[i][j] = matrix[colRow][i];
                colRow--;
            }
        }


        return x;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();
        int y = scan.nextInt();

        int[][]m = new int[x][y];

        for(int i=0;i<m.length;i++){
            for(int j=0;j<m[i].length;j++){
                m[i][j] = scan.nextInt();
            }
        }

        int [][]p = rotate(m);

        for(int i=0;i<p.length;i++){
            for(int j=0;j<p[i].length;j++){
                System.out.print(p[i][j]+" ");
            }
            System.out.println();
        }
    }
}
