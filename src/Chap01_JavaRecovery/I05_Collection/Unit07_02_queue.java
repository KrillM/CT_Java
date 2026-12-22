package Chap01_JavaRecovery.I05_Collection;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class Unit07_02_queue {
    public static void main(String[] args) {
        Queue<Integer> queue = new ArrayDeque<>();

        // 데이터 넣기
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);

        // 데이터 확인 : 안 뺌
        System.out.println(queue.peek());

        // 데이터 빼기
        for(int i=0;i<3;i++){
            System.out.println(queue.poll());
        }

        // 데이터 존재 여부
        System.out.println(queue.isEmpty());
    }
}
