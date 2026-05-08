package collections;

import java.util.LinkedList;

public class LinkedListExample2 {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();

        // addFirst(Object o)
        // addLast(Object o)

        list.add(11);
        list.add(20);
        list.addFirst(10);
        list.addLast(30);

        System.out.println(list);

        // getFirst()
        System.out.println(list.getFirst());
        // getLast()
        System.out.println(list.getLast());

        // removeFirst()
        int out = list.removeFirst();
        System.out.println(out);
        // removeLast()
        out = list.removeLast();
        System.out.println(out);

        System.out.println(list);

        // replaceAll(Collection old, Collection new)
    }
}
