package carpet_cost_calculatorProgramme14;

public class Calculator {

    // Local class: Calculator

    private Floor floor;
    private Carpet carpet;

    // Constructor
    public Calculator(Floor floor, Carpet carpet) {
        this.floor = floor;
        this.carpet = carpet;
    }

    // Method to calculate total cost
    public double getTotalCost() {
        return floor.getArea() * carpet.getCost();
    }
}





