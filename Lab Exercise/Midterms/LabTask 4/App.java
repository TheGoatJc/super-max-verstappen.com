
import MyPackage.MyClass;
import java.util.InputMismatchException;
import java.util.Scanner;
 
public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = -1;
 
        do {
            System.out.println("---------------------------------");
            System.out.println("      MENU OPTIONS      ");
            System.out.println("---------------------------------");
            System.out.println("[1] - Temperature Converter");
            System.out.println("[2] - Even Number Checker");
            System.out.println("[3] - Inches to Centimeter Converter");
            System.out.println("[4] - Area of a Rectangle");
            System.out.println("[5] - Add Range of Numbers");
            System.out.println("[0] - Exit");
            System.out.print("Enter your Choice: ");
 
            try {
                choice = scanner.nextInt();
 
                switch (choice) {
                    case 1:
                        System.out.print("Enter temperature in Celsius: ");
                        double celsius = scanner.nextDouble();
                        double fahrenheit = MyClass.celsiusToFahrenheit(celsius);
                        System.out.printf("%.2f°C is equal to %.2f°F.%n", celsius, fahrenheit);
                        break;
 
                    case 2:
                        System.out.print("Enter an integer: ");
                        int num = scanner.nextInt();
                        if (MyClass.isEven(num)) {
                            System.out.println("The number " + num + " is Even.");
                        } else {
                            System.out.println("The number " + num + " is Odd.");
                        }
                        break;
 
                    case 3:
                        System.out.print("Enter measurement in inches: ");
                        double inches = scanner.nextDouble();
                        MyClass.inchesToCmConverter(inches);
                        break;
 
                    case 4:
                        System.out.print("Enter length: ");
                        double length = scanner.nextDouble();
                        System.out.print("Enter width: ");
                        double width = scanner.nextDouble();
                        double area = MyClass.areaOfRectangle(length, width);
                        System.out.printf("The area of the rectangle is: %.2f%n", area);
                        break;
 
                    case 5:
                        System.out.print("Start Num: ");
                        int start = scanner.nextInt();
                        System.out.print("End Num: ");
                        int end = scanner.nextInt();
                        if (start > end) {
                            System.out.println("Error: Start Num must be less than or equal to End Num.");
                        } else {
                            int sum = MyClass.addRangeOfNumbers(start, end);
                            System.out.println("The sum of the number between " + start + " and " + end + " is: " + sum);
                        }
                        break;
 
                    case 0:
                        System.out.println("Exiting program. Goodbye!");
                        break;
 
                    default:
                        System.out.println("Invalid choice! Please select a number between 0 and 5.");
                        break;
                }
 
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Numbers only (between 0 and 5).");
                scanner.nextLine(); // Clears the invalid input so the loop doesn't freeze
                choice = -1;        // Keeps the program running
            }
 
        } while (choice != 0);
 
        scanner.close();
    }
}
 
 