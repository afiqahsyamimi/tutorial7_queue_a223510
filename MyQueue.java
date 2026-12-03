import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class MyQueue {
    public static void main(String[] args) {

        Stack<String> s = new Stack<>();
        Queue<String> q = new LinkedList<>();

        q.add("A");
        q.add("B");
        q.add("C");
        q.add("D");

        System.out.println("Original Queue: " + q);

        // Move elements from queue to stack
        while (!q.isEmpty()) {
            s.push(q.remove());
        }

        // Move elements from stack back to queue
        while (!s.isEmpty()) {
            q.add(s.pop());
        }

        System.out.println("New Queue: " + q);
    }
}