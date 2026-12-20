package Chap01_JavaRecovery.I05_Collection;

/*

7
101 102 103 102 104 105 103
2
102 103

* */

import java.util.ArrayList;
import java.util.Scanner;

public class Unit03_mes {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int num1 = scan.nextInt();
        ArrayList<Integer> line1 = new ArrayList<>();

        for(int i=0;i<num1;i++){
            line1.add(scan.nextInt());
        }

        int originalInput = line1.size();
//
//        for(int i=0;i<line1.size();i++){
//            System.out.print(line1.get(i)+" ");
//        }
//
//        System.out.println();

        int num2 = scan.nextInt();
        ArrayList<Integer> line2 = new ArrayList<>();
        for(int i=0;i<num2;i++){
            line2.add(scan.nextInt());
        }

        for(int i=0;i<line2.size();i++){
            for(int j=0;j<line1.size();j++){
                if(line2.get(i).equals(line1.get(j))){
                    line1.remove(j);
                }
            }
        }

        int current = line1.size();

        for(int i=0;i<line1.size();i++){
            System.out.print(line1.get(i)+" ");
        }
        System.out.println();
        System.out.println("Removed: " + (originalInput - current));
        System.out.println("Remaining: " + current);

    }
}
