/**
 * Write a method named hasSharedDigit with two parameters of type int.
 * Each number should be within the range of 10 (inclusive) - 99 (inclusive). If one of the numbers is not
 * within the range, the method should return false.
 * The method should return true if there is a digit that appears in both numbers, such as 2 in 12 and 23;
 * otherwise, the method should return false.
 */

public class SharedDigitCheckerProgramme10 {

        // Main method
        public static void main(String[] args) {

            // Calling local method
            boolean result1 = hasSharedDigit(12, 23);
            boolean result2 = hasSharedDigit(9, 99);
            boolean result3 = hasSharedDigit(15, 55);
            boolean result4 = hasSharedDigit(34, 78);

            // Printing results
            System.out.println("hasSharedDigit(12, 23): " + result1);
            System.out.println("hasSharedDigit(9, 99): " + result2);
            System.out.println("hasSharedDigit(15, 55): " + result3);
            System.out.println("hasSharedDigit(34, 78): " + result4);
        }

        // Local method with the logic
        public static boolean hasSharedDigit(int num1, int num2) {
            // Check if both numbers are within the range 10 - 99
            if (num1 < 10 || num1 > 99 || num2 < 10 || num2 > 99) {
                return false;
            }

            // Extract digits
            int num1Tens = num1 / 10;
            int num1Ones = num1 % 10;
            int num2Tens = num2 / 10;
            int num2Ones = num2 % 10;

            // Check for shared digits
            if (num1Tens == num2Tens || num1Tens == num2Ones ||
                    num1Ones == num2Tens || num1Ones == num2Ones) {
                return true;
            }

            return false;
        }
    }




