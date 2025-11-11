/**
 * 11. Write a program in Java to display the pattern like a diamond.
 * <p>
 *       *
 *      ***
 *     *****
 *    *******
 *   *********
 *  ***********
 * *************
 *  ***********
 *   *********
 *    *******
 *     *****
 *      ***
 *       *
 */


public class DiamondShapeProgramme11 {

    public static void main(String[] args) {

        printDiamond();// calling method

    }

    public static void printDiamond() {// creating method to make diamond pattern

        int i = 1;
        int n = 7;


        while (i <= n) {
            int j = 1;
            while (j <= n - i) {
                System.out.print(" ");
                j++;
            }
            int k = 1;
            while (k <= (2 * i - 1)) {
                System.out.print("*");
                k++;
            }


            System.out.println();
            i++;
        }

        i = n - 1;
        while (i >= 1) {
            int j = 1;
            while (j <= n - i) {
                System.out.print(" ");
                j++;
            }

            int k = 1;
            while (k <= (2 * i - 1)) {
                System.out.print("*");
                k++;
            }

            System.out.println();
            i--;
        }
    }
}


