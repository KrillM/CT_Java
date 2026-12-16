package Chap01_JavaRecovery.I01_Basic;

/*

17
John Smith
Software Engineer

* */

import java.util.Scanner;

public class U09_Employee {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        byte age = scan.nextByte();

        // 다음 줄에 nextLine을 읽어오기 위해서는 한 번 더 호출한다.
        scan.nextLine();

        String name = scan.nextLine();
        String dept = scan.nextLine();

        System.out.printf("Employee ID: %05d%n",age);
        System.out.println("Name: "+name);
        System.out.println("Department: "+dept);
    }
}
