package Chap01_JavaRecovery.I03_String;

// Java Coding Test

import java.util.Scanner;

public class U05_reverse {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        String inputSentence = scan.nextLine();
        String[]inputWord = inputSentence.split(" ");

        for(int i=0;i<inputWord.length;i++){
            inputWord[i] = new StringBuilder(inputWord[i]).reverse().toString();
        }

        for(int i=0;i< inputWord.length;i++){
            sb.append(inputWord[i]);

            if(i!=inputWord.length-1) {
                sb.append(" ");
            }
        }

        System.out.println(sb);
    }
}
