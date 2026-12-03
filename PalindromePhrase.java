/**
 TTTK1143 PDPS - Tutorial 7 Queue
 Section B - Question 11
 Student Name: AFIQAH SYAMIMI BINTI MOHD SOUFI
 Student Number: A223510
 **/

 import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class PalindromePhrase {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Read number of test cases
        int T = input.nextInt();
        input.nextLine();

        for (int testCase = 0; testCase < T; testCase++) {

            String line = input.nextLine();

            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            // Store only letters and ignore uppercase/lowercase differences
            for (int i = 0; i < line.length(); i++) {

                char ch = line.charAt(i);

                if (Character.isLetter(ch)) {
                    ch = Character.toLowerCase(ch);

                    stack.push(ch);
                    queue.add(ch);
                }
            }

            boolean isPalindrome = true;

            // Stack reads backward, queue reads forward
            while (!stack.isEmpty()) {

                char fromStack = stack.pop();
                char fromQueue = queue.remove();

                if (fromStack != fromQueue) {
                    isPalindrome = false;
                    break;
                }
            }

            if (isPalindrome) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }

        input.close();
    }
}

// Source: Copilot