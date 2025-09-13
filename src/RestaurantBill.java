/*Here is a simple **Java console app** with clear comments and structured methods,
ideal for teaching purposes. Each restaurant bill calculation is performed by creating an object of a `RestaurantBill`
class. The app uses the **Scanner class** for user input, methods to validate and process input, and separates
input/output functionality for easy understanding.
 */

import java.util.Scanner;

/**
 * Represents a restaurant bill including subtotal, tax, and tip.
 */
public class RestaurantBill {
    private double subtotal;
    private double tax;
    private String serviceQuality; // "good", "ok", or "not good"
    private double tip;
    private double total;

    // Main method to start the application
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create a RestaurantBill object for each run of the app
        RestaurantBill bill = new RestaurantBill();

        bill.inputSubtotal(scanner);
        bill.inputTax(scanner);
        bill.inputServiceQuality(scanner);
        bill.calculateTip();
        bill.calculateTotal();
        bill.outputResults();

        scanner.close();
    }

    /**
     * Prompts the user for the subtotal and validates input.
     */
    public void inputSubtotal(Scanner scanner) {
        System.out.print("Enter the subtotal of your meal: ");
        while (true) {
            if (scanner.hasNextDouble()) {
                subtotal = scanner.nextDouble();
                if (subtotal >= 0) {
                    break;
                } else {
                    System.out.print("Subtotal can't be negative. Try again: ");
                }
            } else {
                System.out.print("Invalid number. Try again: ");
                scanner.next(); // clear invalid input
            }
        }
    }

    /**
     * Prompts the user for the tax amount and validates input.
     */
    public void inputTax(Scanner scanner) {
        System.out.print("Enter the tax amount: ");
        while (true) {
            if (scanner.hasNextDouble()) {
                tax = scanner.nextDouble();
                if (tax >= 0) {
                    break;
                } else {
                    System.out.print("Tax can't be negative. Try again: ");
                }
            } else {
                System.out.print("Invalid number. Try again: ");
                scanner.next();
            }
        }
    }

    /**
     * Prompts the user to rate the service and validates input.
     */
    public void inputServiceQuality(Scanner scanner) {
        System.out.print("Was the service good, ok, or not good? ");
        scanner.nextLine(); // Consume the leftover newline
        while (true) {
            serviceQuality = scanner.nextLine().trim().toLowerCase();
            if (serviceQuality.equals("good") || serviceQuality.equals("ok") || serviceQuality.equals("not good")) {
                break;
            } else {
                System.out.print("Please enter 'good', 'ok', or 'not good': ");
            }
        }
    }

    /**
     * Calculates the tip based on service quality.
     */
    public void calculateTip() {
        double rate = 0;
        switch (serviceQuality) {
            case "good":
                rate = 0.20; // 20% tip for good service
                break;
            case "ok":
                rate = 0.15; // 15% tip for ok service
                break;
            case "not good":
                rate = 0.10; // 10% tip for poor service
                break;
        }
        tip = subtotal * rate;
    }

    /**
     * Calculates the total amount to pay.
     */
    public void calculateTotal() {
        total = subtotal + tax + tip;
    }

    /**
     * Outputs the tip and total to the console.
     */
    public void outputResults() {
        System.out.printf("Calculated tip: $%.2f%n", tip);
        System.out.printf("Total to pay: $%.2f%n", total);
    }
}
/*
*```
*
*        ***
*
*        ### Key Points for Teaching
*
*- **Object Creation**: The app creates a new `RestaurantBill` object for each run, showing a typical use of constructors and object scope.
*        - **Scanner Class**: Used to gather input interactively and validate it via methods dedicated to each type of input.
*        - **Input Validation**: Methods ensure only valid data is processed, helping students understand error handling and user experience.
*        - **Encapsulation**: All bill-related logic is inside the class, emphasizing object-oriented design.
*        - **Method Decomposition**: Each part of the logic (input, calculate, output) is handled by a separate method, showing modular code structure.
*
*This design and code encourage best practices in programming and will help students understand the value of methods, object instantiation, and input validation in console-based Java applications.
*
        */