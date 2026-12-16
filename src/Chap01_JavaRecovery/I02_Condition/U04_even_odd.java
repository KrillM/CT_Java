package Chap01_JavaRecovery.I02_Condition;

import java.util.Scanner;

public class U04_even_odd {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();

        int even = 0;
        int odd = 0;

        int[]cal = new int[num];

        for(int i=0;i<cal.length;i++){
            cal[i] = i+1;
        }

        for(int i=0;i<cal.length;i++){
            if(cal[i]%2==0){
                even += cal[i];
            }
            else {
                odd += cal[i];
            }
        }

        System.out.println(odd + " / " + even);
    }
}
