package Chap01_JavaRecovery.I01_Basic;

import java.util.Scanner;

public class N10_10871 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        short num = scan.nextShort();
        short x = scan.nextShort();

        for(short i =0;i<num;i++){
            short inputNum = scan.nextShort();
            if(inputNum < x) {
                sb.append(inputNum);
                sb.append(" ");
            }
        }

        System.out.println(sb);
    }
}
