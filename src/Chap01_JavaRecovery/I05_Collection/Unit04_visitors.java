package Chap01_JavaRecovery.I05_Collection;

/*

8
user1 user2 user1 user3 user2 user4 user1 user5

* */

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Unit04_visitors {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Set<String> x = new HashSet<>();

        int num = scan.nextInt();
        for(int i=0;i<num;i++){
            x.add(scan.next());
        }

        System.out.println("Total: "+num);
        System.out.println("Unique: "+x.size());
        System.out.println("Duplicate: "+(num-x.size()));

    }
}
