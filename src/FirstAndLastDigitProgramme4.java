/**
 * Write a method named sumFirstAndLastDigit with one parameter of type int called number.
 * The method needs to find the first and the last digit of the parameter number passed to the method,
 * using a loop and return the sum of the first and the last digit of that number.
 * If the number is negative then the method needs to return -1 to indicate an invalid value.
 */
public class FirstAndLastDigitProgramme4 {


    public static void main(String[] args) {
        // --- Calling local method
        System.out.println("Sum of first and last digit of 252 = " + sumFirstAndLastDigit(252));
        System.out.println("Sum of first and last digit of 257 = " + sumFirstAndLastDigit(257));
        System.out.println("Sum of first and last digit of 0 = " + sumFirstAndLastDigit(0));
        System.out.println("Sum of first and last digit of 5 = " + sumFirstAndLastDigit(5));
        System.out.println("Sum of first and last digit of -10 = " + sumFirstAndLastDigit(-10));
    }

    // --- Local static method that contains all logic ---
    public static int sumFirstAndLastDigit(int number) {
        if (number < 0) {
            return -1; // Invalid number (negative)
        }

        int lastDigit = number % 10; // Get last digit

        // Loop to find the first digit
        while (number >= 10) {
            number /= 10; // Remove last digit until one digit remains
        }

        int firstDigit = number; // Remaining number is the first digit

        return firstDigit + lastDigit; // Return the sum
    }
}





