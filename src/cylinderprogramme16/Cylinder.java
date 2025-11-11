package cylinderprogramme16;

    // Local class: Cylinder (extends Circle)
    public class Cylinder extends Circle {
        private double height;

        // Constructor
        public Cylinder(double radius, double height) {
            super(radius); // Call parent constructor
            if (height < 0) {
                this.height = 0;
            } else {
                this.height = height;
            }
        }

        // Getter for height
        public double getHeight() {
            return height;
        }

        // Method to calculate volume
        public double getVolume() {
            return getArea() * height;
        }
    }


