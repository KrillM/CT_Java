package Chap01_JavaRecovery.I05_Collection;

/*

8
ADD 101
ADD 102
PEEK
PROCESS
ADD 103
SIZE
PROCESS
PROCESS

* */

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class Unit08_mesWait {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();
        scan.nextLine();

        Queue<Integer> wait = new ArrayDeque<>();

        for(int i=0;i<x;i++){
            String input = scan.nextLine();
            String[]w1 = new String[2];

            if(input.contains("ADD")){
                w1 = input.split(" ");
                int inputNum = Integer.parseInt(w1[1]);
                wait.offer(inputNum);
            }
            else if(input.contains("PEEK")){
                System.out.println(wait.peek());
            }
            else if(input.contains("PROCESS")){
                System.out.println(wait.poll());
            }
            else {
                if(wait.size() <= 0){
                    System.out.println("EMPTY");
                }
                else {
                    System.out.println(wait.size());
                }
            }
        }

    }
}
