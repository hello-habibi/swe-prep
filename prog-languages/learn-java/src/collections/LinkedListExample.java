package collections;

import java.util.Collections;
import java.util.LinkedList;

public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        // add(Object o)
        // add(index, Object o)
        // addAll(Collection c)

        list.add(10);
        list.add(0, 5);

        LinkedList list1 = new LinkedList();
        list1.add(15);
        list1.add(20);

        list.addAll(list1);

        System.out.println(list);

        // remove(index)
        list.remove(1);
        System.out.println(list);
        // removeAll(Collection c)

        // get(index)
        System.out.println(list.get(2));
        // set(index, Object o)
        int out = (int) list.set(2, 30);
        System.out.println(list);
        System.out.println(out);

        // contains(Object o)
        System.out.println(list.contains(15));
        // containsAll(Collection c)
        System.out.println(list.contains(list1)); // false
        list1.set(1, 30);
        System.out.println(list.containsAll(list1)); // true

        // size()
        System.out.println(list.size());
        // clear()
        list.clear();
        // isEmpty()
        System.out.println(list.isEmpty()); // true
        System.out.println(list1.isEmpty()); // false


        list.add(12);
        list.add(32);
        list.add(12);

        System.out.println( list );

        Collections.sort(list);
        System.out.println(list);
        Collections.shuffle(list);
        System.out.println(list);
        Collections.sort(list, Collections.reverseOrder());
        System.out.println(list);
        Collections.reverse(list);
        System.out.println(list);
    }
}
