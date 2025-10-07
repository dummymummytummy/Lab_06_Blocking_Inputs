import java.util.Scanner;
import java.util.Random;

public class HighOrLow {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random generator = new Random();
        int gen = generator.nextInt(10) + 1;
        int num = 0;
        String trash = "";
        boolean isValid = false;
        System.out.println("Enter a number between 1 and 10:");
        do {
            if (scanner.hasNextInt()) {
                num = scanner.nextInt();
                if (num < 1 || num > 10) {
                    System.out.println("Number out of range. Please enter a number between 1 and 10.");
                } else if (num < gen) {
                    System.out.println(num + " is lower than the random number " + gen);
                } else if (num > gen) {
                    System.out.println(num + " is higher than the random number " + gen);
                } else {
                    System.out.println(num + " is equal to the random number " + gen);
                }
                isValid = true;
            } else {
                trash = scanner.next();
                System.out.println("Invalid input: " + trash + "\nPlease enter a numeric value between 1 and 10.");
            }

        }while(!isValid);
        scanner.close();
    }
}
