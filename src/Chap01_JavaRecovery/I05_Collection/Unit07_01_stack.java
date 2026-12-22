package Chap01_JavaRecovery.I05_Collection;

import java.util.ArrayDeque;
import java.util.Deque;

public class Unit07_01_stack {
    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>();

        // 데이터 넣기
        stack.push(1);
        stack.push(2);
        stack.push(3);

        // 맨 위 데이터 확인: 꺼내지 않음
        System.out.println(stack.peek());

        // 맨 위부터 꺼내기
        for(int i=0;i<3;i++) {
            System.out.println(stack.pop());
        }

        // 빈 값 여부
        System.out.println(stack.isEmpty());

    }
}
