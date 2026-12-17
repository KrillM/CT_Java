package Chap01_JavaRecovery.I03_String;

// developer@example.com

import java.util.Scanner;

public class U04_email {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String email = scan.next();
        int at = email.indexOf("@");

        System.out.println("ID: "+email.substring(0,at));
        System.out.println("Domain: "+email.substring(at + 1));
    }
}
