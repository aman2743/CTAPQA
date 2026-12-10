package JavaCollectionFramewordCode.queueCode;

import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.BlockingDeque;

public class QueueCode1 {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>();
        queue.add("aman");
        queue.add("test");
        queue.add("selenium");
//        System.out.println(queue);
//        queue.poll();
//        System.out.println(queue);
        queue.peek();
        System.out.println(queue);
        queue.offer("java");
        System.out.println(queue);
    }
}
