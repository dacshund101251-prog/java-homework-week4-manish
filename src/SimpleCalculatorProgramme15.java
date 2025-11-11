/**
 * Write a class with the name SimpleCalculator. The class needs two fields (instance variables) with
 * names firstNumber and secondNumber both of type double.
 * Write the following methods (instance methods):
 *
 * ● Method named getFirstNumber without any parameters, it needs to return the value of the
 * firstNumber field.
 * ● Method named getSecondNumber without any parameters, it needs to return the value of
 * the secondNumber field.
 * ● Method named setFirstNumber with one parameter of type double, it needs to set the value
 * of the firstNumber field.
 * ● *Method named setSecondNumber with one parameter of type double, it needs to set the
 * value of the secondNumber field.
 * ● Method named getAdditionResult without any parameters, it needs to return the result of
 * adding the field values of firstNumber and secondNumber.
 * ● Method named getSubtractionResult without any parameters, it needs to return the result of
 * subtracting the field values of the secondNumber from the firstNumber.
 * ● Method named getMultiplicationResult without any parameters, it needs to return the result
 * of multiplying the field values of firstNumber and secondNumber.
 * ● Method named getDivisionResult without any parameters, it needs to return the result of
 * dividing the field values of firstNumber by the secondNumber. In case the value of
 * secondNumber is 0 then return 0.
 */

public class SimpleCalculatorProgramme15 {



        // Main method
        public static void main(String[] args) {
            // Calling local
            runSimpleCalculator();
        }

        // Local method with logic
        public static void runSimpleCalculator() {

            SimpleCalculator calculator = new SimpleCalculator();
            calculator.setFirstNumber(5.0);
            calculator.setSecondNumber(4);
            System.out.println("add= " + calculator.getAdditionResult());
            System.out.println("subtract= " + calculator.getSubtractionResult());

            calculator.setFirstNumber(5.25);
            calculator.setSecondNumber(0);
            System.out.println("multiply= " + calculator.getMultiplicationResult());
            System.out.println("divide= " + calculator.getDivisionResult());
        }

        // Local class with logic
        public static class SimpleCalculator {
            private double firstNumber;
            private double secondNumber;

            // Getter for firstNumber
            public double getFirstNumber() {
                return firstNumber;
            }

            // Getter for secondNumber
            public double getSecondNumber() {
                return secondNumber;
            }

            // Setter for firstNumber
            public void setFirstNumber(double firstNumber) {
                this.firstNumber = firstNumber;
            }

            // Setter for secondNumber
            public void setSecondNumber(double secondNumber) {
                this.secondNumber = secondNumber;
            }

            // Addition method
            public double getAdditionResult() {
                return firstNumber + secondNumber;
            }

            // Subtraction method
            public double getSubtractionResult() {
                return firstNumber - secondNumber;
            }

            // Multiplication method
            public double getMultiplicationResult() {
                return firstNumber * secondNumber;
            }

            // Division method (with zero check)
            public double getDivisionResult() {
                if (secondNumber == 0) {
                    return 0;
                }
                return firstNumber / secondNumber;
            }
        }
    }


