package Chap01_JavaRecovery.I03_String;

/*
Programming
m

* */

import java.util.Scanner;

public class U01_findCharNum {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String word = scan.next();
        char ch = scan.next().charAt(0);
        int num = 0;

        for(int i=0;i<word.length();i++){
            if(ch == word.charAt(i)){
                num+=1;
            }
        }

        System.out.println(num);
    }
}
