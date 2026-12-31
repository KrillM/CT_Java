package Chap01_JavaRecovery.I08_Test;

/*
• 숫자 (48~57): 0~9.
• 영문 대문자 (65~90): A~Z.
• 영문 소문자 (97~122): a~z.
* */

import java.util.Scanner;

public class N01_String {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String x = scan.nextLine();

        boolean isHaku = false;
        boolean isUpper = false;
        boolean isLower = false;
        boolean isNum = false;
        boolean isValid = true;

        if(x.length() >= 8) isHaku = true;

        for(int i=0;i<x.length();i++){
            if(Character.isUpperCase(x.charAt(i))) isUpper = true;
            if(Character.isLowerCase(x.charAt(i))) isLower = true;
            if((int)(x.charAt(i))<58 && (int)(x.charAt(i))>47) isNum = true;

            if(!((int)(x.charAt(i))<58 && (int)(x.charAt(i))>47)
                && !((int)(x.charAt(i))<91 && (int)(x.charAt(i))>64)
                && !((int)(x.charAt(i))<123 && (int)(x.charAt(i))>96)){
                isValid = false;
            }
        }

        if(isUpper && isLower && isNum && isValid && isHaku){
            System.out.println("VALID");
        }
        else {
            System.out.println("INVALID");
        }
    }
}
