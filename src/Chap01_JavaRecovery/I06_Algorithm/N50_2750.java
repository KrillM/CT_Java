package Chap01_JavaRecovery.I06_Algorithm;

/*

5
5
2
3
4
1

* */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class N50_2750 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        List<Integer> x = new ArrayList<>();

        for(int i=0;i<num;i++){
            int inputNum = scan.nextInt();
            x.add(inputNum);
        }

        Collections.sort(x);

        for(int i=0;i<x.size();i++){
            System.out.println(x.get(i));
        }
    }
}
