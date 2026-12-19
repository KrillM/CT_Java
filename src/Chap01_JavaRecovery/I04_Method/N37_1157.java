package Chap01_JavaRecovery.I04_Method;

// A~Z: 65~90
// Mississipi
// zZa
// baaa

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class N37_1157 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String inputWord = scan.next().toUpperCase(Locale.ROOT);

        int[]inputA = new int[inputWord.length()];

        for(int i=0;i<inputA.length;i++){
            inputA[i] = (int)inputWord.charAt(i);
        }

        // 정수만 됨
        int[] inputB = Arrays.stream(inputA).distinct().toArray();
        int[] cnt = new int[inputB.length];

        for(int i=0;i<inputB.length;i++){
            for(int j=0;j<inputA.length;j++){
                if(inputB[i]==inputA[j]){
                    cnt[i]++;
                }
            }
        }

//        System.out.println(Arrays.toString(inputA));
//        System.out.println(Arrays.toString(inputB));
//        System.out.println(Arrays.toString(cnt));

        int maxIdx = 0;
        int maxAl = 0;

        for(int i=0;i<cnt.length;i++){
            if(maxAl<cnt[i]){
                maxAl = cnt[i];
                maxIdx = i;
            }
        }

        int cntMax = 0;

        for(int i=0;i<cnt.length;i++){
            if(cnt[i]==maxAl){
                cntMax++;
            }
        }

//        System.out.println(maxAl);
//        System.out.println(maxIdx);
//        System.out.println(cntMax);

        if(cntMax>1){
            System.out.println("?");
        }
        else {
            System.out.println((char)inputB[maxIdx]);
        }
    }
}
