package Chap01_JavaRecovery.I05_Collection;

/*

5 5
101 102 103 104 104
103 104 105 106 106

* */

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Unit06_set {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();

        Set<Integer> aSet = new HashSet<>();
        Set<Integer> bSet = new HashSet<>();

        for(int i=0;i<a;i++){
            aSet.add(scan.nextInt());
        }

        for(int i=0;i<b;i++){
            bSet.add(scan.nextInt());
        }

        // 교집합
        Set<Integer>common = new HashSet<>(aSet);
        common.retainAll(bSet);

        // 차집합
        Set<Integer>onlyA = new HashSet<>(aSet);
        onlyA.removeAll(bSet);

        Set<Integer>onlyB = new HashSet<>(bSet);
        onlyB.removeAll(aSet);

        // 합집합
        Set<Integer>union = new HashSet<>(aSet);
        union.addAll(bSet);

        System.out.println("Common: "+common.size());
        System.out.println("Only A: "+onlyA.size());
        System.out.println("Only B: "+onlyB.size());
        System.out.println("Union: "+union.size());

    }
}
