package Chap01_JavaRecovery.I01_Basic;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class U10_brNst {
    public static void main(String[] args) throws IOException {
        // 1000000000 2000000000 3

        // Scanner보다 더 많고 빠른 입력을 필요할 때
        // 기본 데이터 타입은 문자열이다.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // BufferedReader의 데이터를 처리할 때
        StringTokenizer st = new StringTokenizer(br.readLine());

        // 정수, 실수는 아래와 같이 처리
        long a = Long.parseLong(st.nextToken());
        long b = Long.parseLong(st.nextToken());
        long c = Long.parseLong(st.nextToken());

        System.out.println(a+b+c);
        System.out.println(a*b);
        System.out.println(a/c);
        System.out.println(a%c);
    }
}
