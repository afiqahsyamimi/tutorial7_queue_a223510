import java.util.LinkedList;
import java.util.Queue;

public class SimpleQueueExample {
    public static void main(String[] args) {

        // Create a queue using LinkedList
        Queue<String> queue = new LinkedList<>();

        // Enqueue (add) elements
        queue.add("Alice");
        queue.add("Bob");
        queue.add("Charlie");

        // Display the queue
        System.out.println("Queue: " + queue);

        // Access the front element using peek()
        System.out.println("Front element: " + queue.peek());

        // Dequeue (remove) an element
        String removed = queue.remove();
        System.out.println("Removed element: " + removed);

        // Display the queue after removal
        System.out.println("Queue after dequeue: " + queue);

        // Check the size of the queue
        System.out.println("Queue size: " + queue.size());
    }
}