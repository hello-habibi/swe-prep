package pracsrc;

public class BinaryConversion {
    public static String convert(int num) {
        String binary = "";
        while (num != 0) {
            binary = num % 2 + binary;
            num /= 2;
        }

        return binary;
    }
    public static void main(String[] args) {
       int num = 16;
        System.out.println(convert(num));
    }
}
