package exceptions;

import java.util.Scanner;

class AgeIsNegativeException extends Exception {
    String errorMessage;

    public AgeIsNegativeException(String message) {
        errorMessage = message;
    }

    @Override
    public String toString() {
        return errorMessage;
    }
}

public class CustomExceptionHandling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            int age = sc.nextInt();

            if (age < 0) {
                throw new AgeIsNegativeException("Age cannot be negative!");
            }
        } catch (AgeIsNegativeException ex) {
            System.out.println(ex);
        }
    }
}
