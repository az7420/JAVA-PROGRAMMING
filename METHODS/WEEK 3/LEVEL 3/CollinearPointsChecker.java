import java.util.Scanner;

public class CollinearPointsChecker {
    public static void main(String[] args) {
        // Sample points to check (A, B, C)
        double x1 = 2, y1 = 4;  // Point A
        double x2 = 4, y2 = 6;  // Point B
        double x3 = 6, y3 = 8;  // Point C

        // Check collinearity using slope method
        boolean slopeMethod = areCollinearBySlope(x1, y1, x2, y2, x3, y3);
        System.out.println("Using slope method: Points are " + (slopeMethod ? "collinear" : "not collinear"));

        // Check collinearity using area method
        boolean areaMethod = areCollinearByArea(x1, y1, x2, y2, x3, y3);
        System.out.println("Using area method: Points are " + (areaMethod ? "collinear" : "not collinear"));

        // Additional test with user input
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nEnter coordinates for three points to check collinearity:");
        System.out.print("Point 1 (x1 y1): ");
        x1 = scanner.nextDouble();
        y1 = scanner.nextDouble();
        
        System.out.print("Point 2 (x2 y2): ");
        x2 = scanner.nextDouble();
        y2 = scanner.nextDouble();
        
        System.out.print("Point 3 (x3 y3): ");
        x3 = scanner.nextDouble();
        y3 = scanner.nextDouble();
        
        // Check collinearity using both methods
        slopeMethod = areCollinearBySlope(x1, y1, x2, y2, x3, y3);
        areaMethod = areCollinearByArea(x1, y1, x2, y2, x3, y3);
        
        System.out.println("\nResults for user-input points:");
        System.out.println("Using slope method: Points are " + (slopeMethod ? "collinear" : "not collinear"));
        System.out.println("Using area method: Points are " + (areaMethod ? "collinear" : "not collinear"));
        
        scanner.close();
    }

    /**
     * Checks if three points are collinear using the slope method
     * @param x1 x-coordinate of point A
     * @param y1 y-coordinate of point A
     * @param x2 x-coordinate of point B
     * @param y2 y-coordinate of point B
     * @param x3 x-coordinate of point C
     * @param y3 y-coordinate of point C
     * @return true if points are collinear, false otherwise
     */
    public static boolean areCollinearBySlope(double x1, double y1, double x2, double y2, double x3, double y3) {
        // Handle vertical line cases (undefined slopes)
        if (x1 == x2 && x2 == x3) {
            return true; // All points on same vertical line
        }
        if (x1 == x2 || x2 == x3) {
            return false; // Only two points share x-coordinate
        }

        // Calculate slopes
        double slopeAB = (y2 - y1) / (x2 - x1);
        double slopeBC = (y3 - y2) / (x3 - x2);
        double slopeAC = (y3 - y1) / (x3 - x1);

        // Check if slopes are equal (with tolerance for floating point precision)
        final double EPSILON = 1e-10;
        return Math.abs(slopeAB - slopeBC) < EPSILON && Math.abs(slopeBC - slopeAC) < EPSILON;
    }

    /**
     * Checks if three points are collinear using the area of triangle method
     * @param x1 x-coordinate of point A
     * @param y1 y-coordinate of point A
     * @param x2 x-coordinate of point B
     * @param y2 y-coordinate of point B
     * @param x3 x-coordinate of point C
     * @param y3 y-coordinate of point C
     * @return true if points are collinear (area ≈ 0), false otherwise
     */
    public static boolean areCollinearByArea(double x1, double y1, double x2, double y2, double x3, double y3) {
        double area = 0.5 * (x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2));
        
        // Consider floating point precision issues
        final double EPSILON = 1e-10;
        return Math.abs(area) < EPSILON;
    }
}