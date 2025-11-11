package cylinderprogramme16;

public class Circle {
    // Local class: Circle
        private double radius;

        // Constructor
        public Circle(double radius) {
            if (radius < 0) {
                this.radius = 0;
            } else {
                this.radius = radius;
            }
        }

        // Getter for radius
        public double getRadius() {
            return radius;
        }

        // Method to calculate area
        public double getArea() {
            return radius * radius * Math.PI;
        }
    }


