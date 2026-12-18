package Chap01_JavaRecovery.I04_Method;

/*

3 3
100 120 80
90 110 100
150 130 120

* */


import java.util.Arrays;
import java.util.Scanner;

public class Unit05_mes {

    static long[]getProcessTotal(int[][]data){
        int[][]x = data;

        long [] total = new long[x.length];

        for(int i=0;i<total.length;i++){
            total[i] = 0;
            for(int j=0;j<x[i].length;j++){
                total[i] += (long)x[i][j];
            }
        }

        return total;
    }

    static long[]getDayTotal(int[][]data){
        int[][]x = data;

        long [] total = new long[x[0].length];

        for(int i=0;i<total.length;i++){
            total[i] = 0;
            for(int j=0;j<x.length;j++){
                total[i] += (long)x[j][i];
            }
        }

        return total;
    }

    static long getTotal(int[][]data){
        int[][]x = data;

        long total = 0;

        for(int i=0;i<x.length;i++){
            for(int j=0;j<x[i].length;j++){
                total += (long)x[i][j];
            }
        }

        return total;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();
        int y = scan.nextInt();

        int[][] m = new int[x][y];

        for(int i=0;i<m.length;i++){
            for(int j=0;j<m[i].length;j++){
                m[i][j] = scan.nextInt();
            }
        }

        long [] processTotal = getProcessTotal(m);
        long [] dayTotal = getDayTotal(m);
        long total = getTotal(m);

        System.out.print("Process: ");

        for(int i=0;i<processTotal.length;i++){
            System.out.print(processTotal[i]+" ");
        }
        System.out.println();
        System.out.print("Day: ");

        for(int i=0;i<dayTotal.length;i++){
            System.out.print(dayTotal[i]+" ");
        }
        System.out.println();

        System.out.println("Total: " + total);

    }
}
