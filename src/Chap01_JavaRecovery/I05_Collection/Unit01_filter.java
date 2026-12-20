package Chap01_JavaRecovery.I05_Collection;

/*

6 50
30 80 50 20 90 40

* */

import java.util.ArrayList;
import java.util.Scanner;

public class Unit01_filter {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<Integer> x= new ArrayList<>();

        int inputNum = scan.nextInt();
        int miniNum = scan.nextInt();
        int moreNum = 0;

        while (inputNum > 0){
            int addNum = scan.nextInt();
            x.add(addNum);
            inputNum--;

            if(addNum >= miniNum){
                moreNum++;
            }
        }

        if(moreNum > 0){
            for(int i=0;i<x.size();i++){
                if(x.get(i)>= miniNum){
                    System.out.print(x.get(i)+" ");
                }
            }
            System.out.println();
        }
        else {
            System.out.println("EMPTY");
        }

        System.out.println("Count: " + moreNum);
    }
}
