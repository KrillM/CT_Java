package Chap01_JavaRecovery.I04_Method;

/*

5
aabbcc
abca
happy
aabbaa
abc

* */

import java.util.Scanner;

public class Unit09_repeatGroup {

    static boolean isGroupWord(String word){
        boolean isRepeat = false;
        int checkTime = word.length()-1;

        while (checkTime > 1){
            if(word.charAt(checkTime) == word.charAt(checkTime-1)){
                isRepeat = true;
                break;
            }
            checkTime--;
        }

        return isRepeat;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        int cnt = 0;

        for(int i=0;i<num;i++){
            String word = scan.next();
            boolean isRepeat = isGroupWord(word);
//            System.out.println(isRepeat);
            if(isRepeat) cnt++;
        }

        System.out.println(cnt);
    }
}
