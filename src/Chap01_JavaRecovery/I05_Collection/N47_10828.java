package Chap01_JavaRecovery.I05_Collection;

/*

14
push 1
push 2
top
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
top

* */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

public class N47_10828 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Stack<Integer> stack = new Stack<>();
        StringBuilder sb = new StringBuilder();
        int num = Integer.parseInt(br.readLine());

        for(int i=0;i<num;i++){
            String word = br.readLine();

            if(word.startsWith("push ")){
                String[]w1 = word.split(" ");
                int pushNum = Integer.parseInt(w1[1]);
                stack.push(pushNum);
            }
            else if(word.equals("pop")){
                sb.append(stack.empty() ? -1 : stack.pop()).append('\n');
            }
            else if(word.equals("size")){
                sb.append(stack.size()).append('\n');
            }
            else if(word.equals("empty")){
                sb.append(stack.empty() ? 1 : 0).append('\n');
            }
            else if(word.equals("top")){
                sb.append(stack.empty() ? -1 : stack.peek()).append('\n');
            }
        }

        System.out.println(sb);
    }
}
