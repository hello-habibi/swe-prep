package sorting;

import java.util.Arrays;
import java.util.Comparator;

public class ArraysComparatorExample {
    public static void main(String[] args) {
        Integer[] intArray = {5, 2, 9, 1, 5, 6};

        // Sort the array in descending order using a custom comparator
        Arrays.sort(intArray, new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return b - a; // Reverse the order by subtracting 'a' from 'b'
            }
        });

        // Print the sorted array
        System.out.println("Sorted Array (Descending): " + Arrays.toString(intArray));
    }

}
