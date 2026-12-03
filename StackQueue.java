/**
 TTTK1143 PDPS - Tutorial 7 Queue
 Section B - Question 10
 Student Name: AFIQAH SYAMIMI BINTI MOHD SOUFI
 Student Number: A223510
 **/

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class StackQueue {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Read number of test cases
        int T = input.nextInt();
        input.nextLine();

        for (int testCase = 0; testCase < T; testCase++) {

            String line = input.nextLine();

            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            // Process each character
            for (int i = 0; i < line.length(); i++) {

                char ch = line.charAt(i);

                // If it is a letter, push onto stack
                if (Character.isLetter(ch)) {
                    stack.push(ch);
                }

                // If it is an asterisk, pop from stack
                // and enqueue to queue
                else if (ch == '*') {
                    if (!stack.isEmpty()) {
                        queue.add(stack.pop());
                    }
                }
            }

            // Display stack
            System.out.print("[ ");
            for (int i = stack.size() - 1; i >= 0; i--) {
            System.out.print(stack.get(i) + " ");
            }
            System.out.print("] ");

            // Display queue
            System.out.print("[ ");
            for (char ch : queue) {
                System.out.print(ch + " ");
            }
            System.out.println("]");
        }

        input.close();
    }
}