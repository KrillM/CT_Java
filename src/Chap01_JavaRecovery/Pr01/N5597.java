package Chap01_JavaRecovery.Pr01;

/*

3
1
4
5
7
9
6
10
11
12
13
14
15
16
17
18
19
20
21
22
23
24
25
26
27
28
29
30

* */

import java.util.Scanner;

public class N5597 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        byte[]classRoom = new byte[30];
        byte[]submit = new byte[28];

        for(int i=0;i<classRoom.length;i++){
            classRoom[i] = (byte)(i+1);
        }

        for(int i=0;i<submit.length;i++){
            submit[i]= scan.nextByte();
        }

        byte x1 = 0;
        byte x2 = 0;

        for(int i=0;i<classRoom.length;i++){
            for(int j=0;j<submit.length;j++){
                if(classRoom[i]==submit[j]){
                    break;
                }

                if(j==submit.length-1 && classRoom[i]!=submit[submit.length-1]){
                    if(x1 == 0 ){
                        x1 = classRoom[i];
                    }
                    else {
                        x2 = classRoom[i];
                    }
                }
            }
        }

        System.out.println(x1);
        System.out.println(x2);

    }
}
