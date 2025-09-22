import java.util.Scanner;

public class Calculator {

    // Method for addition
    public static double add(double a, double b) {
        return a + b;
    }

    // Method for subtraction
    public static double subtract(double a, double b) {
        return a - b;
    }

    // Method for multiplication
    public static double multiply(double a, double b) {
        return a * b;
    }

    // Method for division
    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("⚠️ Error: Division by zero!");
            return a; // keep previous result
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double result = 0;

        System.out.println("===== Multi-Operation Calculator =====");
        System.out.println("Instructions:");
        System.out.println("1. Enter a mathematical expression (e.g., 10+5*2-3).");
        System.out.println("2. Type 'exit' to quit.");

        while (true) {
            System.out.print("\nEnter expression (or type 'exit'): ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Calculator closed. Goodbye!");
                break;
            }

            // Add spaces around operators to simplify parsing
            String processedInput = input.replaceAll("\\+", " + ")
                                        .replaceAll("-", " - ")
                                        .replaceAll("\\*", " * ")
                                        .replaceAll("/", " / ");

            // Split by spaces (now includes spaces for all operators)
            String[] tokens = processedInput.split(" ");
            try {
                if (tokens.length < 3) {
                    System.out.println("⚠️ Please enter a valid expression (e.g., 10+5-2)");
                    continue;
                }

                // Start with the first number
                result = Double.parseDouble(tokens[0]);

                // Process operators and numbers
                for (int i = 1; i < tokens.length; i += 2) {
                    String operator = tokens[i];
                    double nextNum = Double.parseDouble(tokens[i + 1]);

                    switch (operator) {
                        case "+":
                            result = add(result, nextNum);
                            break;
                        case "-":
                            result = subtract(result, nextNum);
                            break;
                        case "*":
                            result = multiply(result, nextNum);
                            break;
                        case "/":
                            result = divide(result, nextNum);
                            break;
                        default:
                            System.out.println("⚠️ Invalid operator: " + operator);
                            break;
                    }
                }

                System.out.println("✅ Result: " + result);

            } catch (Exception e) {
                System.out.println("⚠️ Invalid input. Please try again.");
            }
        }

        scanner.close();
    }
}
