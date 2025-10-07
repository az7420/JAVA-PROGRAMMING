public class TrigonometricCalculator {

    public static void main(String[] args) {
        // Example usage
        double angle = 45.0; // Angle in degrees

        double[] trigValues = calculateTrigonometricFunctions(angle);
        
        System.out.println("Angle: " + angle + " degrees");
        System.out.println("Sine: " + trigValues[0]);
        System.out.println("Cosine: " + trigValues[1]);
        System.out.println("Tangent: " + trigValues[2]);
    }

    /**
     * Calculates sine, cosine, and tangent of a given angle in degrees.
     * 
     * @param angle The angle in degrees.
     * @return An array where:
     *         - index 0: sine of the angle
     *         - index 1: cosine of the angle
     *         - index 2: tangent of the angle
     */
    public static double[] calculateTrigonometricFunctions(double angle) {
        // Convert angle from degrees to radians
        double radians = Math.toRadians(angle);
        
        // Calculate sine, cosine, and tangent
        double sinValue = Math.sin(radians);
        double cosValue = Math.cos(radians);
        double tanValue = Math.tan(radians);
        
        // Return the results as an array
        return new double[] { sinValue, cosValue, tanValue };
    }
}