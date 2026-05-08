package arrays;

import java.util.Arrays;
import java.util.Comparator;

public class ArraysSortExample {
    public static void main(String[] args) {
        int[] numbers = {1, 5, 2, 8, 9, 3, 2, 4, 2, 4};
        int[] dummy = numbers.clone();

        System.out.println(Arrays.toString(dummy));
        // Arrays.sort(arr)
        Arrays.sort(dummy);
        System.out.println(Arrays.toString(dummy));

        dummy = numbers.clone();
        System.out.println(Arrays.toString(dummy));

        // Arrays.sort(arr, fromIndex, toIndex)
        Arrays.sort(dummy, 1, 4);
        System.out.println(Arrays.toString(dummy));

        /*
        // Using comparator
        dummy = numbers.clone();
        Arrays.sort(dummy, new Comparator<Integer>() {
            @Override
            public int compare(int a, int b) {
                return b - a; // Reverse the order by subtracting 'a' from 'b'
            }
        });
         */
    }
}
