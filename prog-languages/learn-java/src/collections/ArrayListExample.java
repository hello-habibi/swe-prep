package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        // add(Object o)         // boolean
        // add(index, Object o)

        numbers.add(10);
        numbers.add(15);
        numbers.add(1, 12);

        System.out.println(numbers);

        // size() -> return size (int)
        System.out.println(numbers.size());

        // remove(index) -> return deleted object
        int out = numbers.remove(1); // 12
        System.out.println(numbers);
        System.out.println(out);

        // get(index) -> value
        System.out.println(numbers.get(1));
        // System.out.println(numbers.get(2)); // IndexOutOfBoundsException

        // set(index, Object) -> old value
        out = numbers.set(1, 20);  // return old value
        System.out.println(numbers);
        System.out.println(out); // 15

        // contains(Object o) -> true/false
        System.out.println(numbers.contains(10)); // true;
        System.out.println(numbers.contains(30)); // false;

        // addAll(Collection c)
        // removeAll(Collection c)

        numbers.add(2);
        numbers.add(1);
        numbers.add(72);
        System.out.println(numbers);

        // Collections.sort(Collection c)
        Collections.sort(numbers);
        System.out.println(numbers);

        // Collections.shuffle()
        Collections.shuffle(numbers);
        System.out.println(numbers);

        // isEmpty()
        System.out.println(numbers.isEmpty()); // false

        // iteration ArrayList
        // way-I
        for (int i = 0; i < numbers.size(); i++) {
            System.out.print(numbers.get(i) + " ");
        }
        System.out.println();


        // way-II
        // using for-each
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println();

        // way-III
        // using iterator
        Iterator it = numbers.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();
    }
}
