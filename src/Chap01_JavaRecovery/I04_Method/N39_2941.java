package Chap01_JavaRecovery.I04_Method;

/*

ljes=njak
ddz=z=
nljj
c=c=
dz=ak

* */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class N39_2941 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String x = br.readLine().trim();

        String[] croatia = {"c=","c-","dz=","d-","lj","nj","s=","z="};
        for(String c : croatia){
            x = x.replace(c,"*");
        }

        System.out.println(x.length());
    }
}
