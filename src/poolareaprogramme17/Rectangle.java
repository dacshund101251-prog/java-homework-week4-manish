package poolareaprogramme17;

public class Rectangle {
    // Local class: Rectangle
        private double width;
        private double length;

        // Constructor
        public Rectangle(double width, double length) {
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

        // Getter for width
        public double getWidth() {
            return width;
        }

        // Getter for length
        public double getLength() {
            return length;
        }

        // Method to calculate area
        public double getArea() {
            return width * length;
        }
    }



