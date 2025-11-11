package carpet_cost_calculatorProgramme14;

public class Carpet {

    // Local class: Carpet

    private double cost;

    // Constructor
    public Carpet(double cost) {
        if (cost < 0) {
            this.cost = 0;
        } else {
            this.cost = cost;
        }
    }

    // Getter for cost
    public double getCost() {
        return cost;
    }
}


