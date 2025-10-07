import java.util.Scanner;

public class CtoFConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double celsius = 0;
        double fahrenheit = 0;
        System.out.println("Enter temperature in Celsius: ");
        String trash = "";
        boolean isValid = false;

        do{
            if(scanner.hasNextDouble())
            {
                celsius = scanner.nextDouble();
                fahrenheit = (celsius * 9/5) + 32;
                System.out.println(celsius + " degrees Celsius is " + fahrenheit + " degrees Fahrenheit");

                isValid = true;
            }

            else
            {
                trash = scanner.next();
                System.out.println("Invalid input. Please enter a numeric value for Celsius temperature: ");
            }

        }
        while(!isValid);
        scanner.close();

    }
}
