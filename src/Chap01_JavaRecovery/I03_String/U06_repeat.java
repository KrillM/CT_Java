package Chap01_JavaRecovery.I03_String;

// AAABBCCCCDAA

import java.util.Scanner;

public class U06_repeat {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        Scanner scan = new Scanner(System.in);
        String inputWord = "AAABBCCCCDAA";

        short alphaCount = 1;
        char comAlpha = 'a';

        for(int i=0;i<inputWord.length();i++){
            if(comAlpha == inputWord.charAt(i)){
                alphaCount+=1;
            }
            else {
                comAlpha = inputWord.charAt(i);
                if(alphaCount>1){
                    sb.append(alphaCount);
                    alphaCount=1;
                }
                sb.append(comAlpha);
            }
        }

        System.out.println(sb);

    }
}
