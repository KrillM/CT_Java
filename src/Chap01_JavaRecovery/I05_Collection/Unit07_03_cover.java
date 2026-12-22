package Chap01_JavaRecovery.I05_Collection;

// {[()]}
// ()[]{}

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Unit07_03_cover {

    static boolean isValid(String text){
        Deque<Character>inputText = new ArrayDeque<>();

        if(text.length()%2!=0){
            return false;
        }

        for(int i=0;i<text.length();i++) {
            char current = text.charAt(i);

            if (current == '[' || current == '(' || current == '{') {
                inputText.push(current);
            } else {
                if (inputText.isEmpty()) {
                    return false;
                }

                char open = inputText.pop();

                if (current == ']' && open != '[') {
                    return false;
                }

                if (current == ')' && open != '(') {
                    return false;
                }

                if (current == '}' && open != '{') {
                    return false;
                }
            }
        }
        return inputText.isEmpty();
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String word = scan.next();
        boolean isCoverable = isValid(word);

        if(isCoverable){
            System.out.println("YES");
        }
        else {
            System.out.println("NO");
        }
    }
}
