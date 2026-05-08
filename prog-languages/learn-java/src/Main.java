import java.util.Arrays;
import java.util.Comparator;

public class Main {
    static void printArray(Integer[] numbers) {
        for (Integer number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println();
    }

    static void printArray(Integer[][] points) {
        for (int i = 0; i < points.length; i++) {
            for (int j = 0; j < points[i].length; j++) {
                System.out.print(points[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Integer[] numbers = {1, 2, 3};

        // Sort the array in ascending order using Comparator(default order)
        Arrays.sort(numbers, Comparator.naturalOrder());
        printArray(numbers);

        // Sort the array in descending order using Comparator
        Arrays.sort(numbers, Comparator.reverseOrder());
        printArray(numbers);

        String s = "Hello";
        System.out.println(s.substring(1));
    }
}
