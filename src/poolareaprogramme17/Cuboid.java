package poolareaprogramme17;

   // Local class: Cuboid (extends Rectangle)
    public  class Cuboid extends Rectangle {
        private double height;

        // Constructor
        public Cuboid(double width, double length, double height) {
            super(width, length); // Call parent constructor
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



