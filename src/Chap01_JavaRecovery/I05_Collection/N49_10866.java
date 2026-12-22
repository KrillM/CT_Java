package Chap01_JavaRecovery.I05_Collection;

/*

15
push_back 1
push_front 2
front
back
size
empty
pop_front
pop_back
pop_front
size
empty
pop_back
push_front 3
empty
front

* */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

public class N49_10866 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        Deque<Integer> deque = new ArrayDeque<>();

        int num = Integer.parseInt(br.readLine());

        for(int i=0;i<num;i++){
            String input = br.readLine();

            if(input.startsWith("push_front ")){
                String[]w1 = input.split(" ");
                int inputNum = Integer.parseInt(w1[1]);
                deque.offerFirst(inputNum);
            }
            else if(input.startsWith("push_back ")){
                String[]w1 = input.split(" ");
                int inputNum = Integer.parseInt(w1[1]);
                deque.offerLast(inputNum);
            }
            else if(input.equals("pop_front")){
                sb.append(deque.isEmpty() ? -1 : deque.pollFirst()).append('\n');
            }
            else if(input.equals("pop_back")){
                sb.append(deque.isEmpty() ? -1 : deque.pollLast()).append('\n');
            }
            else if(input.equals("size")){
                sb.append(deque.size()).append('\n');
            }
            else if(input.equals("empty")){
                sb.append(deque.isEmpty() ? 1 :0).append('\n');
            }
            else if(input.equals("front")){
                sb.append(deque.isEmpty() ? -1 : deque.peekFirst()).append('\n');
            }
            else if(input.equals("back")){
                sb.append(deque.isEmpty() ? -1 : deque.peekLast()).append('\n');
            }
        }

        System.out.println(sb);
    }
}
