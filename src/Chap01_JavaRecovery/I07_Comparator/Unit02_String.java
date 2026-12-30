package Chap01_JavaRecovery.I07_Comparator;

import java.util.Arrays;

public class Unit02_String {
    public static void main(String[] args) {
        String[]names = {"Sooah", "Jisu", "Yena", "Eden"};
        Arrays.sort(names, (a,b)-> a.compareTo(b));
        System.out.println(Arrays.toString(names));

        // 길이 정렬
        String[]crews = {"Sooah", "Jisu", "Yena", "Eden"};
        Arrays.sort(crews, (a,b)->Integer.compare(a.length(), b.length()));
        System.out.println(Arrays.toString(crews));
    }
}
