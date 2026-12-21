package Chap01_JavaRecovery.I05_Collection;

/*

3 5
1 2 4
2 3 4 5 6

* */

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class N46_1269 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();
        int y = scan.nextInt();

        Set<Integer> xSet = new HashSet<>();
        Set<Integer> ySet = new HashSet<>();

        for(int i=0;i<x;i++){
            xSet.add(scan.nextInt());
        }

        for(int i=0;i<y;i++){
            ySet.add(scan.nextInt());
        }

        Set<Integer> xOnly = new HashSet<>(xSet);
        xOnly.removeAll(ySet);

        Set<Integer> yOnly = new HashSet<>(ySet);
        yOnly.removeAll(xSet);

        int xNum = xOnly.size();
        int yNum = yOnly.size();

        System.out.println(xNum+yNum);
    }
}
