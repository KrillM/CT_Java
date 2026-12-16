package Chap01_JavaRecovery.I02_Condition;

// 1 20

import java.util.Scanner;

public class U09_sosu {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        short x = scan.nextShort();
        short y = scan.nextShort();
        short totalSosu = 0;

        for(int i=x;i<=y;i++){
            int num = 0;
            for(int j=1;j<=i;j++){
                if(i%j==0) num+=1;
            }

            if(num==2){
                sb.append(i);
                sb.append(" ");
                totalSosu+=1;
            }
        }

        if(totalSosu==0){
            System.out.println("None "+"/"+" Count: " + totalSosu);
        }
        else {
            System.out.println(sb +"/" +" Count: " + totalSosu);
        }
    }
}
