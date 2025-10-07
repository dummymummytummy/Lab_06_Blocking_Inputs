
import java.util.Scanner;

public class FuelCosts {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double numGallons = 0;
        double milesPerGallon = 0;
        double pricePerGallon = 0;
        double totalCost = 0;
        double totalMiles = 0;
        String trash = "";
        boolean isValid = false;

        do {
            System.out.println("Enter number of gallons of gas in the tank: ");
            if (scanner.hasNextDouble()) {
                numGallons = scanner.nextDouble();
                isValid = true;
            } else {
                trash = scanner.next();
                System.out.println("Invalid input: " + trash + "\nPlease enter a numeric value.");
            }
        } while (!isValid);

        isValid = false;


        do {
            System.out.println("Enter fuel efficiency in miles per gallon: ");
            if (scanner.hasNextDouble()) {
                milesPerGallon = scanner.nextDouble();
                isValid = true;
            } else {
                trash = scanner.next();
                System.out.println("Invalid input: " + trash + "\nPlease enter a numeric value.");
            }
        } while (!isValid);


        isValid = false;


        do {
            System.out.println("Enter the price of gas per gallon: ");
            if (scanner.hasNextDouble()) {
                pricePerGallon = scanner.nextDouble();
                isValid = true;
            } else {
                trash = scanner.next();
                System.out.println("Invalid input: " + trash + "\nPlease enter a numeric value.");
            }
        } while (!isValid);


        totalMiles = numGallons * milesPerGallon;
        totalCost = (100 / milesPerGallon) * pricePerGallon;

        System.out.println("The cost to drive 100 miles is $" + totalCost);
        System.out.println("The car can go " + totalMiles + " miles with a full tank.");

        scanner.close();
    }
}
