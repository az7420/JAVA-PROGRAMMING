import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter the base of the triangle (in inches): ");
        double baseInches = input.nextDouble();
        
        System.out.print("Enter the height of the triangle (in inches): ");
        double heightInches = input.nextDouble();
        
        // Calculate area in square inches
        double areaSquareInches = 0.5 * baseInches * heightInches;
        
        // Convert area to square centimeters (1 inch = 2.54 cm)
        double areaSquareCm = areaSquareInches * Math.pow(2.54, 2);
        
        System.out.printf("The area of the triangle is %.2f square inches and %.2f square centimeters%n", areaSquareInches, areaSquareCm);
        
        input.close();
    }
}