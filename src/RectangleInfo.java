import java.util.Scanner;

public class RectangleInfo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double length = 0;
        double width = 0;
        double area = 0;
        double perimeter = 0;
        double diagonal = 0;
        String trash = "";
        boolean isValid = false;
        do {
            System.out.println("enter the length of the rectangle: ");
            if (scanner.hasNextDouble())
            {
                length = scanner.nextDouble();
                isValid = true;
            } else
            {
                trash = scanner.next();
                System.out.println("Invalid input: " + trash + "\nPlease enter a numeric value.");
            }
        } while (!isValid);
        isValid = false;
        do{
            System.out.println("enter the width of the rectangle: ");
            if(scanner.hasNextDouble()){

                width = scanner.nextDouble();
                isValid = true;

            } else
            {
                trash = scanner.next();
                System.out.println("Invalid input: " + trash + "\nPlease enter a numeric value.");
            }
        }while(!isValid);

        area = length * width;
        perimeter = 2 * (length + width);
        diagonal = Math.sqrt((length * length) + (width * width));
        System.out.println("The area of the rectangle is " + area);
        System.out.println("The perimeter of the rectangle is " + perimeter);
        System.out.println("The length of the diagonal is " + diagonal);
        scanner.close();

    }
}
