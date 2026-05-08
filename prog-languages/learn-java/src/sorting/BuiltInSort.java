package sorting;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;

public class BuiltInSort {
    public static void main(String[] args) {
        // Array: int(1D)
        int[] numbers = {3, 1, 2};
        // Sort Arrays in Ascending order
        Arrays.sort(numbers);

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

    }
}
