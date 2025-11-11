package carpet_cost_calculatorProgramme14;

public class Floor {
    // Local class: Floor
          private double width;
        private double length;

        // Constructor
        public Floor(double width, double length) {
            if (width < 0) {
                this.width = 0;
            } else {
                this.width = width;
            }

            if (length < 0) {
                this.length = 0;
            } else {
                this.length = length;
            }
        }

        // Method to calculate area
        public double getArea() {
            return width * length;
        }
    }

