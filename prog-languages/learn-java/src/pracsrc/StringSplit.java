package pracsrc;

public class StringSplit {
    public static void main(String[] args) {
        String s =  "  hello     world  ";
        String[] words = s.split("\\s+"); // \\s+ for whitespaces

        int left = 0;
        int right = words.length - 1;

        while (left < right) {
            String temp = words[left];
            words[left] = words[right];
            words[right] = temp;

            left++;
            right--;
        }

        // return String.join(" ", words);
    }
}
