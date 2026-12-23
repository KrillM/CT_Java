package Chap01_JavaRecovery.Pr01;

import java.util.Scanner;

public class N9506 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        while(true) {
            int num = scan.nextInt();
            if (num == -1) {
                break;
            } else {
                int add = 0;
                int cnt = 0;

                for (int i = 1; i <= num; i++) {
                    if (num % i == 0) {
                        add += i;
                        cnt++;
                    }
                }

                add -= num;

                if (num != add) {
                    System.out.println(num + " is NOT perfect.");
                } else {
                    int[] x = new int[cnt];
                    int idx = 0;

                    for (int i = 1; i <= num; i++) {
                        if (num % i == 0) {
                            x[idx] = i;
                            idx++;
                        }
                    }

                    System.out.print(x[cnt - 1] + " = ");

                    for (int i = 0; i < cnt - 1; i++) {
                        if (i == cnt - 2) {
                            System.out.print(x[i]);
                        } else {
                            System.out.print(x[i] + " + ");
                        }
                    }
                    System.out.println();
                }
            }
        }
    }
}
