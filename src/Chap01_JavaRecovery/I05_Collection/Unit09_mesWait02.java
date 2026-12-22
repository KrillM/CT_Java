package Chap01_JavaRecovery.I05_Collection;

/*

10
NORMAL 101
NORMAL 102
URGENT 999
FRONT
BACK
PROCESS
URGENT 888
CANCEL
SIZE
PROCESS

* */

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Unit09_mesWait02 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        scan.nextLine();

        Deque<Integer> wait = new ArrayDeque<>();

        for(int i=0;i<num;i++){
            String word = scan.nextLine();
            String[]w1 = new String[2];

            if(word.contains("NORMAL")){
                w1 = word.split(" ");
                int addNum = Integer.parseInt(w1[1]);
                wait.offer(addNum);
            }
            else if(word.contains("URGENT")){
                w1 = word.split(" ");
                int addNum = Integer.parseInt(w1[1]);
                wait.offerFirst(addNum);
            }
            else if(word.contains("FRONT")){
                System.out.println(wait.peekFirst());
            }
            else if(word.contains("BACK")){
                System.out.println(wait.peekLast());
            }
            else if(word.contains("PROCESS")){
                System.out.println(wait.pollFirst());
            }
            else if(word.contains("CANCEL")){
                System.out.println(wait.pollLast());
            }
            else {
                if(wait.size()<=0){
                    System.out.println("EMPTY");
                }
                else {
                    System.out.println(wait.size());
                }
            }
        }
    }
}
