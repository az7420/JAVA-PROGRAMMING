import java.util.Scanner;

public class GeometryCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Input coordinates for two points
        System.out.println("Enter coordinates for Point 1 (x1 y1):");
        double x1 = scanner.nextDouble();
        double y1 = scanner.nextDouble();
        
        System.out.println("Enter coordinates for Point 2 (x2 y2):");
        double x2 = scanner.nextDouble();
        double y2 = scanner.nextDouble();
        
        // Calculate and display Euclidean distance
        double distance = calculateEuclideanDistance(x1, y1, x2, y2);
        System.out.printf("Euclidean distance between the points: %.2f%n", distance);
        
        // Calculate and display line equation
        double[] lineEquation = findLineEquation(x1, y1, x2, y2);
        System.out.println("Equation of the line: y = " + lineEquation[0] + "x + " + lineEquation[1]);
        
        scanner.close();
    }
    
    /**
     * Calculates the Euclidean distance between two points
     * @param x1 x-coordinate of first point
     * @param y1 y-coordinate of first point
     * @param x2 x-coordinate of second point
     * @param y2 y-coordinate of second point
     * @return Euclidean distance between the points
     */
    public static double calculateEuclideanDistance(double x1, double y1, double x2, double y2) {
        double deltaX = x2 - x1;
        double deltaY = y2 - y1;
        return Math.sqrt(Math.pow(deltaX, 2) + Math.pow(deltaY, 2));
    }
    
    /**
     * Finds the equation of a line given two points
     * @param x1 x-coordinate of first point
     * @param y1 y-coordinate of first point
     * @param x2 x-coordinate of second point
     * @param y2 y-coordinate of second point
     * @return array containing slope (m) and y-intercept (b)
     */
    public static double[] findLineEquation(double x1, double y1, double x2, double y2) {
        // Handle vertical line case (undefined slope)
        if (x1 == x2) {
            // For vertical lines, we'll represent as x = x1
            // We'll use Double.POSITIVE_INFINITY for slope and x1 as "intercept"
            return new double[]{Double.POSITIVE_INFINITY, x1};
        }
        
        double slope = (y2 - y1) / (x2 - x1);
        double yIntercept = y1 - slope * x1;
        
        return new double[]{slope, yIntercept};
    }
}