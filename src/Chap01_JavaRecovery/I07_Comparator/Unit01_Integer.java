package Chap01_JavaRecovery.I07_Comparator;

import java.util.Arrays;

public class Unit01_Integer {
    public static void main(String[] args) {

        // Integer.Compare
        int x = Integer.compare(10, 20); //-1 순서 대로
        int y = Integer.compare(20, 20); // 0 순서 동일
        int z = Integer.compare(30, 20); // 1 순서 역순

        System.out.println(x +" " + y +" "+z);

        // Integet ASC
        Integer[]numbers = {5,3,8,1,2};

        // 람다식으로 작성
        Arrays.sort(numbers, (a,b)-> Integer.compare(a,b)); // 반대는 내림차순
        System.out.println(Arrays.toString(numbers));

    }
}
