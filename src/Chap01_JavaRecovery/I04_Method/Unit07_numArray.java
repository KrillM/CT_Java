package Chap01_JavaRecovery.I04_Method;

// 0~9: 48~57

// g0en2T0s8eSoft

import java.util.Scanner;

public class Unit07_numArray {

    static int extractNumber(String text){
        String inputText = "";

        for(int i=0;i<text.length();i++){
            inputText += text.charAt(i);
        }

        String num = "";

        for(int i=0;i<inputText.length();i++){
            if(inputText.charAt(i) > 47 && inputText.charAt(i) < 58){
                num += inputText.charAt(i);
            }
        }

        int x = Integer.parseInt(num);
        return x;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String x = scan.next();
        System.out.println(extractNumber(x));
    }
}
