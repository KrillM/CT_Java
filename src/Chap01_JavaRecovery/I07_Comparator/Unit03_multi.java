package Chap01_JavaRecovery.I07_Comparator;

import java.util.Arrays;

public class Unit03_multi {
    public static void main(String[] args) {
        int[][]employees = {
            {101, 90},
            {102, 95},
            {103, 90},
            {104, 80},
            {105, 95}
        };

        Arrays.sort(employees, (a,b)->{
            int result = Integer.compare(b[1], a[1]);

            if(result!= 0) return result;

            return Integer.compare(a[0], b[0]);
        });

        for(int i=0;i<employees.length;i++){
            for(int j=0;j<employees[i].length;j++){
                System.out.print(employees[i][j]+" ");
            }
            System.out.println();
        }

    }
}
