package Chap01_JavaRecovery.I05_Collection;

/*

6
ADD Design
ADD Coding
INSERT 1 Review
UPDATE 0 Planning
REMOVE 2
ADD Test

* */

import java.util.ArrayList;
import java.util.Scanner;

public class Unit02_program {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        scan.nextLine();
        ArrayList<String> words = new ArrayList<>();

        for(int i=0;i<n;i++){
            String inputWord = scan.nextLine();
            String[]p = new String[2];
            String[]x = new String[3];

            if(inputWord.contains("INSERT")){
                x = inputWord.split(" ");
                int idx = Integer.parseInt(x[1]);
                words.add(idx, x[2]);
            }
            else if(inputWord.contains("UPDATE")){
                x = inputWord.split(" ");
                int idx = Integer.parseInt(x[1]);
                words.set(idx, x[2]);
            }
            else if(inputWord.contains("REMOVE")){
                p = inputWord.split(" ");
                int idx = Integer.parseInt(p[1]);
                words.remove(idx);
            }
            else {
                p = inputWord.split(" ");
                words.add(p[1]);
            }
        }

        for(int i=0;i<words.size();i++){
            System.out.print(words.get(i)+" ");
        }
        System.out.println();
        System.out.println("Count: "+words.size());

    }
}
