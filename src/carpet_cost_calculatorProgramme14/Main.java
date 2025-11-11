package carpet_cost_calculatorProgramme14;

public class Main {


    // Main method
    public static void main(String[] args) {
        // Calling local method
        runCarpetCostCalculator();
    }

    // Local method with all logic
    public static void runCarpetCostCalculator() {
        Carpet carpet = new Carpet(3.5);
        Floor floor = new Floor(2.75, 4.0);
        Calculator calculator = new Calculator(floor, carpet);
        System.out.println("total= " + calculator.getTotalCost());

        carpet = new Carpet(1.5);
        floor = new Floor(5.4, 4.5);
        calculator = new Calculator(floor, carpet);
        System.out.println("total= " + calculator.getTotalCost());
    }

}
