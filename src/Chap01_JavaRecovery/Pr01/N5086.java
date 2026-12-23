package Chap01_JavaRecovery.Pr01;

/*

8 16
32 4
17 5
0 0

* */

import java.util.Scanner;

public class N5086 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        while(true){
            int x = scan.nextInt();
            int y = scan.nextInt();

            if(x==0 && x==y){
                break;
            }
            else if (x % y == 0) {
                System.out.println("multiple");
            }
            else if (y % x ==0){
                System.out.println("factor");
            }
            else {
                System.out.println("neither");
            }

        }
    }
}
