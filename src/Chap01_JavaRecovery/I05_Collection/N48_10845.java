package Chap01_JavaRecovery.I05_Collection;

/*

15
push 1
push 2
front
back
size
empty
pop
pop
pop
size
empty
pop
push 3
empty
front

* */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;

public class N48_10845 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        ArrayDeque<Integer>queue = new ArrayDeque<>();

        int num = Integer.parseInt(br.readLine());

        for(int i=0;i<num;i++){
            String input = br.readLine();

            if(input.startsWith("push ")){
                String[]w1 = input.split(" ");
                int inputNum = Integer.parseInt(w1[1]);
                queue.offer(inputNum);
            }
            else if(input.equals("pop")){
                sb.append(queue.isEmpty() ? -1 : queue.poll()).append('\n');
            }
            else if(input.equals("size")){
                sb.append(queue.size()).append('\n');
            }
            else if(input.equals("empty")){
                sb.append(queue.isEmpty() ? 1 :0).append('\n');
            }
            else if(input.equals("front")){
                sb.append(queue.isEmpty() ? -1 : queue.peekFirst()).append('\n');
            }
            else if(input.equals("back")){
                sb.append(queue.isEmpty() ? -1 : queue.peekLast()).append('\n');
            }
        }

        System.out.println(sb);
    }
}
