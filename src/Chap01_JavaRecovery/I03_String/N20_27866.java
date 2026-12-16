package Chap01_JavaRecovery.I03_String;

import java.util.Scanner;

public class N20_27866 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String word = scan.next();
        short idx = scan.nextShort();
        System.out.println(word.charAt(idx-1));
    }
}
