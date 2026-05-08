package collections;

import java.util.LinkedList;
import java.util.Queue;
public class QueueExample {
    public static void main(String[] args) {
        Queue queue = new LinkedList();
        Queue <Integer> queue1 = new LinkedList<>();

        /*
        * add()
        *  * if adding new element successfully return true;
        *  * else return Exception
        *
        * offer()
        *  * if adding new element successfully return true;
        *  * else return false
        *
        *
        * * */

        System.out.println(queue1.add(10));      // true
        System.out.println(queue1.offer(11)); // true

        System.out.println(queue1.size());       // 2
        System.out.println(queue1.isEmpty());    // false

        System.out.println(queue1.peek()); // 10
        System.out.println(queue1.poll()); // 10
        System.out.println(queue1.poll()); // 11
        System.out.println(queue1.poll()); // null

        for (int i = 0; i < 5; i++) queue1.offer(i * 10);

        System.out.println(queue1.contains(20)); // true
        System.out.println(queue1.contains(60)); // false

        while (!queue1.isEmpty()) {
            System.out.println(queue1.poll());
        }
    }
}
