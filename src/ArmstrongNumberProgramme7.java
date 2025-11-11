/**
 * Write a program to input any number and check if it Armstrong number or not
 * 153 = (1*1*1)+(5*5*5)+(3*3*3)
 * where:
 * (1*1*1)=1
 * (5*5*5)=125
 * (3*3*3)=27
 * So:
 * 1+125+27=153
 */


import java.util.Scanner;

public class ArmstrongNumberProgramme7 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- Taking user input ---
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // --- Calling the local method to check if it's an Armstrong number ---
        if (isArmstrong(number)) {
            System.out.println(number + " is an Armstrong number.");
        } else {
            System.out.println(number + " is NOT an Armstrong number.");
        }

        scanner.close();
    }

    // --- Local static method that contains all logic ---
    public static boolean isArmstrong(int number) {
        int originalNumber = number;
        int sum = 0;

        while (number > 0) {
            int digit = number % 10;       // Get the last digit
            sum += (digit * digit * digit); // Add cube of digit to sum
            number /= 10;                   // Remove last digit
        }

        return sum == originalNumber; // Return true if Armstrong number
    }
}






