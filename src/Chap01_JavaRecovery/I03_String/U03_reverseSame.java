package Chap01_JavaRecovery.I03_String;

// Level

import java.util.Locale;
import java.util.Scanner;

public class U03_reverseSame {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String inputWord = scan.next();

        String changeWord = inputWord.toUpperCase(Locale.ROOT);
        String compareWord = "";

        int wordIndex = changeWord.length()-1;

        while (wordIndex > -1){
            compareWord += changeWord.charAt(wordIndex);
            wordIndex--;
        }

        if(changeWord.equals(compareWord)){
            System.out.println("YES");
        }
        else {
            System.out.println("NO");
        }
    }
}
