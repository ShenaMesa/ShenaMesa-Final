import java.util.LinkedList;
import java.util.Queue;

public class StudentQueue {
    
    public static void main(String[] args) {
        // Queue is implemented using the LinkedList class
        Queue<String> studentQueue = new LinkedList<String>();

        // Adding people to the queue (FIFO: First-In, First-Out)
        studentQueue.add("Shena");
        studentQueue.add("Nicole");
        studentQueue.add("Grace");
        
        System.out.println(studentQueue.poll());
        
        System.out.println("Current Student Queue:" + studentQueue);
    }
}