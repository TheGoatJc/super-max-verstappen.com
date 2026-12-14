
package  MyPackage;
 
public class MyClass {
 
    // Problem 1: Temperature Converter (Celsius to Fahrenheit)
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 1.8) + 32;
    }
 
    // Problem 2: Even Number Checker
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }
 
    // Problem 3: Inches to Centimeters Converter (static void)
    public static void inchesToCmConverter(double inches) {
        // Uses 2.4 as specified in the lab instructions
        double cm = inches * 2.4;
        System.out.printf("%.2f inches is equal to %.2f cm.%n", inches, cm);
    }
 
    // Problem 4: Area of a Rectangle
    public static double areaOfRectangle(double length, double width) {
        return length * width;
    }
 
    // Problem 5: Recursive Method to Add Range of Numbers
    public static int addRangeOfNumbers(int start, int end) {
        if (start > end) {
            return 0;
        }
        if (start == end) {
            return start;
        }
        return start + addRangeOfNumbers(start + 1, end);
    }
}
 