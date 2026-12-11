package JavaCollectionFramewordCode.queueCode;

import java.util.PriorityQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class QueueCode2 {
    public static void main(String[] args) {
        PriorityQueue<Integer> queue = new PriorityQueue<>();
//        queue.add(60);
        queue.offer(30);
        queue.offer(10);
        queue.offer(20);

        System.out.println("Queue elements: " + queue);
//        System.out.println("Head of the queue: " + queue.peek());
//        System.out.println("Removed element: " + queue.poll());
//        System.out.println("Queue after removal: " + queue);
    }
}
