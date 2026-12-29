package Chap01_JavaRecovery.I06_Algorithm;

/*

5
30 10 50 20 40

* */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Unit04_Sort {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        List<Integer> x = new ArrayList<>();

        for(int i=0;i<num;i++){
            int inputNum = scan.nextInt();
            x.add(inputNum);
        }

        Collections.sort(x);

        System.out.println("Min: "+x.get(0));
        System.out.println("Max: "+x.get(num-1));
        System.out.println("Median: "+x.get((num-1)/2));
        System.out.println("Range: "+(x.get(num-1)-x.get(0)));
    }
}
