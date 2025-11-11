public class RightAngleTriangleProgramme5 {
    public static void main(String[] args) {
        //  Calling local method
    }

    // --- Local static method that contains all the logic ---
    public static void printTriangle() {
        int rows = 5; // Number of rows in the triangle

        // Outer loop controls the number of rows
        for (int i = 1; i <= rows; i++) {

            // Inner loop prints '@' symbols for each row
            for (int j = 1; j <= i; j++) {
                System.out.print("@");
            }

            // Move to the next line after each row
            System.out.println();
        }
    }
}





