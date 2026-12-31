package Chap01_JavaRecovery.I08_Test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class N02_Keep {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int days = Integer.parseInt(st.nextToken());
        ArrayList<Integer> output = new ArrayList<>();

        for(int i=0;i<days;i++){
            while (!st.hasMoreTokens()){
                st = new StringTokenizer(br.readLine());
            }
            int addOutput = Integer.parseInt(st.nextToken());
            output.add(addOutput);
        }

        long[]x = new long[output.size()-2];
        int idx = 0;

        for(int i = output.size()-1;i>1;i--) {
            x[idx] = (long)output.get(i)+(long)output.get(i-1)+(long)output.get(i-2);
            idx++;
        }

        long[]y = new long[x.length];
        idx = 0;

        for(int i=x.length-1;i>-1;i--){
            y[idx] = x[i];
            idx ++;
        }

        long max = 0;
        int day = 1;

        for(int i=0;i<y.length;i++){
            if(max < y[i]){
                max = y[i];
                day = i+1;
            }
        }

        System.out.println(day);
        System.out.println(max);

    }
}
