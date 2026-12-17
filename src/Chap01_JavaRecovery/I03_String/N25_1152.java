package Chap01_JavaRecovery.I03_String;

// The Curious Case of Benjamin Button

import java.util.Scanner;

public class N25_1152 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String inputSentence = scan.nextLine();
        String formatInput = inputSentence.trim();

        if(formatInput.isEmpty()){
            System.out.println(0);
        }
        else {
            String[] wordNums = formatInput.split(" ");
            System.out.println(wordNums.length);
        }
    }

}
