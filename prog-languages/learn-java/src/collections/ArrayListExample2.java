package collections;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListExample2 {
    public static void main(String[] args) {
        ArrayList numbers = new ArrayList();

        numbers.add(1);
        numbers.add(10);
        numbers.add(5);
        numbers.add(3);
        numbers.add(19);
        numbers.add(2);

        ArrayList newNumbersList = new ArrayList<>();

        // numbers.addAll(numbers);
        // System.out.println(numbers);

        newNumbersList.addAll(numbers);
        System.out.println(newNumbersList);
        newNumbersList.addAll(2, newNumbersList);

        System.out.println(newNumbersList);

        newNumbersList.removeAll(numbers);
        System.out.println(numbers);
        System.out.println(newNumbersList); // []

        Collections.shuffle(numbers);
        System.out.println(numbers);

        Collections.sort(numbers);
        System.out.println(numbers);

        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println(numbers);
    }
}
