package Chap01_JavaRecovery.I02_Condition;

import java.util.Scanner;

/*
8
10 0 20 30 0 -1 40 50

* */

public class U08_available {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        short inputNum = scan.nextShort();

        short printNum = 0;
        int totalNum = 0;

        for(int i=0;i<inputNum;i++){
            int x = scan.nextInt();

            if(x==0){
                continue;
            }
            else if(x==-1){
                break;
            }
            else{
                printNum+=1;
                totalNum+=x;
            }
        }

        System.out.println(printNum);
        System.out.println(totalNum);
    }
}
