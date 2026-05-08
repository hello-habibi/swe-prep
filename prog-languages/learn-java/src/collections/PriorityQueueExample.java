package collections;

import java.util.Iterator;
import java.util.PriorityQueue;

public class PriorityQueueExample {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.offer(10);
        pq.offer(34);
        pq.offer(8);
        pq.offer(8);  // allow duplicates

        Iterator it = pq.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        for (int num : pq) {
            System.out.println(num);
        }

        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }

        // add // offer
        // element // peek
        // remove // poll

        // in priorityQueue hetarogenous data is not allowed
        PriorityQueue pq1 = new PriorityQueue();
        pq1.add(10);
        pq.add(20);
        // pq.add("nahid"); // not allowed
    }
}
