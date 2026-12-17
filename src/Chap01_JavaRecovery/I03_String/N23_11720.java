package Chap01_JavaRecovery.I03_String;

import java.util.Scanner;

public class N23_11720 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        byte num = scan.nextByte();
        String inputNums = scan.next();
        String changeNums = inputNums.substring(0, num);
        int total = 0;

        for(int i=0;i<changeNums.length();i++){
            // getNumericValue(): 문자 '1'을 그대로 숫자 1로 변환해줌
            total += Character.getNumericValue(changeNums.charAt(i));
        }
        System.out.println(total);

    }
}
