package Chap01_JavaRecovery.I03_String;

// Java 2026 Coding

import java.util.Scanner;

public class U02_stringType {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String sentence = scan.nextLine();

        int upper = 0;
        int lower = 0;
        int num = 0;
        int blank = 0;

        for(int i=0;i<sentence.length();i++){
            if(Character.isUpperCase(sentence.charAt(i))){
                upper+=1;
            }
            if(Character.isLowerCase(sentence.charAt(i))){
                lower+=1;
            }
            if(sentence.charAt(i) == ' '){
                blank+=1;
            }
            // 아스키코드를 통해 비교함
            if(sentence.charAt(i) <= '9' && sentence.charAt(i) >= '0') {
                num+=1;
            }
        }

        System.out.println(upper);
        System.out.println(lower);
        System.out.println(num);
        System.out.println(blank);
    }
}
