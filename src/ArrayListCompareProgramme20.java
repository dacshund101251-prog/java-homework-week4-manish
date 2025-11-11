/**ArrayList<String> c1= new ArrayList<String>();
 c1.add("Red");
 c1.add("Green");
 c1.add("Black");
 c1.add("White");
 c1.add("Pink");
 ArrayList<String> c2= new ArrayList<String>();
 c2.add("Red");
 c2.add("Green");
 c2.add("Black");
 1. c2.add("Pink");
 *
 */

import java.util.ArrayList;

public class ArrayListCompareProgramme20 {

           // Main method first
        public static void main(String[] args) {
            // Calling local method
            compareArrayLists();
        }

        // Local method with logic
        public static void compareArrayLists() {
            // Declare and initialize first ArrayList
            ArrayList<String> c1 = new ArrayList<String>();
            c1.add("Red");
            c1.add("Green");
            c1.add("Black");
            c1.add("White");
            c1.add("Pink");

            // Declare and initialize second ArrayList
            ArrayList<String> c2 = new ArrayList<String>();
            c2.add("Red");
            c2.add("Green");
            c2.add("Black");
            c2.add("Pink"); // Added "Pink" instead of "White"

            // Compare the two ArrayLists for exact equality (order and elements)
            if (c1.equals(c2)) {
                System.out.println("Both ArrayLists are equal.");
            } else {
                System.out.println("ArrayLists are not equal.");
            }

            // Show elements that are in c1 but not in c2
            ArrayList<String> missing = new ArrayList<>(c1);
            missing.removeAll(c2);
            System.out.println("Elements in c1 but not in c2: " + missing);
        }
    }



