/**
 * Write a programme to input any number and check if it is prime or not.
 * (Prime number is a number that is greater than 1 and divided by 1 or itself only. In other words,
 * prime numbers can't be divided by other numbers than itself or 1. For example 2, 3, 5, 7, 11, 13,
 * 17.... are the prime numbers.)
 */


import java.util.Scanner;

public class PrimeNumberCheckProgramme9 {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- Taking user input ---
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // --- Calling the local method to check if the number is prime ---
        if (isPrime(number)) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is NOT a prime number.");
        }

        scanner.close();
    }

    // --- Local static method that contains all logic ---
    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false; // Numbers <= 1 are not prime
        }

        // Check for factors from 2 up to sqrt(number)
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false; // Found a factor, not prime
            }
        }

        return true; // No factors found, number is prime
    }


}
