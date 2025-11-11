
import java.util.Scanner;

class DigitSumChallengeProgramme2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int result = sumDigits(number);

        if (result == -1) {
            System.out.println("Invalid input! Please enter a number with at least two digits (positive only).");
        } else {
            System.out.println("Sum of digits in " + number + " = " + result);
        }
        scanner.close();
    }

    // --- Local method with logic ---
    public static int sumDigits(int number) {
        if (number < 10) {
            return -1; // Invalid value for single-digit or negative numbers
        }

        int sum = 0;

        // Process each digit until the number becomes 0
        while (number > 0) {
            int digit = number % 10; // Extract last digit
            sum += digit;            // Add it to sum
            number /= 10;            // Remove last digit
        }

        return sum; // Return total sum of digits
    }
}

