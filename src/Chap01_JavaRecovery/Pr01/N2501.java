package Chap01_JavaRecovery.Pr01;

import java.util.*;

public class N2501 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        List<Integer> x = new ArrayList<>();

        for(int i=1;i<=num;i++){
            if(num%i==0) x.add(i);
        }

        int input = scan.nextInt();

        if(input <= 0  || input > x.size()){
            System.out.println(0);
        }
        else {
            System.out.println(x.get(input-1));
        }
    }
}
