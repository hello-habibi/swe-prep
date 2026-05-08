package pracsrc;

import java.util.Arrays;
import java.util.Comparator;

public class LargestConcatenatedInteger {

    public static String largestNumber(int[] nums) {
        if (nums == null || nums.length == 0) {
            return "0";
        }

        // Convert integers to strings for custom sorting
        String[] numStrings = new String[nums.length];
        for (int i = 0; i < nums.length; i++) {
            numStrings[i] = String.valueOf(nums[i]);
        }

        // Use custom comparator for sorting
        Arrays.sort(numStrings, new LargerNumberComparator());

        // Handle leading zeros
        if (numStrings[0].equals("0")) {
            return "0";
        }

        // Concatenate the sorted strings to form the largest number
        StringBuilder result = new StringBuilder();
        for (String numString : numStrings) {
            result.append(numString);
        }

        return result.toString();
    }

    private static class LargerNumberComparator implements Comparator<String> {
        @Override
        public int compare(String a, String b) {
            // Concatenate a + b and b + a, then compare
            return (b + a).compareTo(a + b);
        }
    }

    public static void main(String[] args) {
        // Example usage
        int[] nums = {3, 30, 34, 5, 9};
        String result = largestNumber(nums);
        System.out.println("Largest concatenated number: " + result);
    }
}
