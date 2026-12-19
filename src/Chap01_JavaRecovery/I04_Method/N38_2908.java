package Chap01_JavaRecovery.I04_Method;

// A~Z: 65~90
// 734 893
// 221 231
// 839 237

import java.util.Scanner;

public class N38_2908 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String inputX = scan.next();
        String inputY = scan.next();

        char[]formatX = new char[inputX.length()];
        char[]formatY = new char[inputY.length()];

        int cntFormat = formatX.length-1;
        int inputNum = 0;

        while (cntFormat > -1){
            formatX[cntFormat] = inputX.charAt(inputNum);
            formatY[cntFormat] = inputY.charAt(inputNum);

            cntFormat--;
            inputNum++;
        }

        String inputCharX = "";
        String inputCharY = "";

        for(int i=0;i<formatX.length;i++){
//            System.out.print(formatX[i]);
            inputCharX += formatX[i];
        }

        for(int i=0;i<formatY.length;i++){
//            System.out.print(formatY[i]);
            inputCharY += formatY[i];
        }

        int printX = Integer.parseInt(inputCharX);
        int printY = Integer.parseInt(inputCharY);

        if(printX>printY){
            System.out.println(printX);
        }
        else {
            System.out.println(printY);
        }
    }
}
