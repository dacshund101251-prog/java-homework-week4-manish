/**
 * Display left angle triangle of * using nested for loops
 *     *
 *    * *
 *   * * *
 *  * * * *
 * * * * * *
 */

public class LeftAngleTriangleProgramme12 {

    // Main method
    public static void main(String[] args) {
        // Calling local method
        printLeftAngleTriangle();
    }

    // Local method with logic
    public static void printLeftAngleTriangle() {
        int rows = 5; // Number of rows in the triangle

        // Outer loop for rows
        for (int i = 1; i <= rows; i++) {
            // Inner loop for printing stars in each row
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            // Move to the next line after each row
            System.out.println();
        }
    }
}


