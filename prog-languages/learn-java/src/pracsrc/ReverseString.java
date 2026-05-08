package pracsrc;

public class ReverseString {
    public static String reverseString(String input) {
        if (input.length() == 1) {
            return input;
        }
        System.out.println(input);
        return reverseString(input.substring(1)) + input.charAt(0);
    }

    public static void printStringBackWords(String input) {
        if (input == null || input.isEmpty()) {
            return;
        }
        printStringBackWords(input.substring(1));
        System.out.println(input.charAt(0));
    }

    public static void main(String[] args) {
        String message = "Hello";
        System.out.println(reverseString(message));
        printStringBackWords(message);
    }
}
