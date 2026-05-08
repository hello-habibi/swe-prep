package arrays;

import java.sql.Array;
import java.util.Arrays;
import java.util.List;

public class ArraysClassMethods {
    public static void main(String[] args) {
        // Arrays.asList()
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4);
        System.out.println(numbers);

        System.out.println(numbers instanceof List);   // true
        System.out.println(numbers instanceof Arrays); // false

        Integer[] nums = {1, 2, 3};
        numbers = Arrays.asList(nums);
        System.out.println(numbers);

        // Arrays.binarySearch(arr, target)
        // Arrays.sort(numbers); // not work
        // you need to array objects
        int[] arr = {4, 2, 5, 2, 6, 6, 6, 6, 6};

        Arrays.sort(arr, 0, arr.length);
        // or simply Arrays.sort(arr)

        System.out.println(Arrays.binarySearch(arr, 4)); // 2
        System.out.println(Arrays.binarySearch(arr, 9)); // -10 '10th position(insert)

        int[] a = {1,2,3};
        int[] b = {1,2,3};

        System.out.println(Arrays.compare(a, b));  // 0, when equal

        b[1] = 3;

        System.out.println(Arrays.compare(a, b)); // -1, a < b

        b[1] = 1;

        System.out.println(Arrays.compare(a, b)); // 1, a > b

        // Arrays.copyOf(oldArray, elements)
        int[] c = Arrays.copyOf(b, 10);
        System.out.println(Arrays.toString(c));   // [1, 1, 3, 0, 0, 0, 0, 0, 0, 0]

        int[] d = Arrays.copyOfRange(arr, 2, 5); // [2, 5) -> [2,3,4] (index)
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(d));

        // Arrays.equals()
        b[1] = 2;
        System.out.println(Arrays.equals(a,b));  // true

        // Arrays.fill(array, value)
        System.out.println(Arrays.toString(c));
        Arrays.fill(c, 10);
        System.out.println(Arrays.toString(c));
        // Arrays.fill(array, from, to, value)
        Arrays.fill(c, 2, 5, 50);
        System.out.println(Arrays.toString(c));

        // Arrays.mismatch(arr1, arr2)
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));
        System.out.println(Arrays.mismatch(a, b)); // -1, when a == b (contents)

        b[1] = 3;
        System.out.println(Arrays.mismatch(a, b)); // 1, where mismatch started...
    }
}
