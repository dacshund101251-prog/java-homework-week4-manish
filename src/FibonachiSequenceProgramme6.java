/**
 * Print the sequence 1 1 2 3 5 8 13 21 (Fibonacci number)
 */

public class FibonachiSequenceProgramme6 {

        public static void main(String[] args) {
            // Call to the local method that prints Fibonacci numbers
            printFibonacci(8);  // prints first 8 Fibonacci numbers
        }

        // Local method containing all logic
        public static void printFibonacci(int n) {
            int first = 1, second = 1;
            System.out.print(first + " " + second);

            for (int i = 3; i <= n; i++) {
                int next = first + second;
                System.out.print(" " + next);
                first = second;
                second = next;
            }
        }
    }

