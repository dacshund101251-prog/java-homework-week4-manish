/**
 * Create a HashMap object called people that will store String keys and Integer
 * values: And use for each loop to iterate the value from Map.
 */

import java.util.HashMap;
import java.util.Map;

public class CalledPeopleProgramme19 {

          // Main method first
        public static void main(String[] args) {
            // Calling local method
            displayPeopleMap();
        }

        // Local method with logic
        public static void displayPeopleMap() {
            // HashMap with String keys and Integer values
            HashMap<String, Integer> people = new HashMap<>();

            // Add some key-value pairs
            people.put("Gaurav", 35);
            people.put("Divyesh", 30);
            people.put("Hardeep", 32);

            // Iterate over the map using for-each loop and print entries
            for (Map.Entry<String, Integer> entry : people.entrySet()) {
                String name = entry.getKey();
                Integer age = entry.getValue();
                System.out.println(name + " : " + age);
            }
        }
    }


