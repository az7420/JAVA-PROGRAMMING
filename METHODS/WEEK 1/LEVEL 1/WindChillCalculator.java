public class WindChillCalculator {

    public static void main(String[] args) {
        // Example usage
        double temperature = 32.0; // in Fahrenheit
        double windSpeed = 10.0;   // in miles per hour

        double windChill = calculateWindChill(temperature, windSpeed);
        System.out.printf("Wind Chill Temperature: %.2f°F%n", windChill);
    }

    /**
     * Calculates the wind chill temperature using the given formula.
     * 
     * @param temperature the air temperature in Fahrenheit
     * @param windSpeed the wind speed in miles per hour
     * @return the wind chill temperature in Fahrenheit
     */
    public static double calculateWindChill(double temperature, double windSpeed) {
        // Formula: windChill = 35.74 + 0.6215*temp + (0.4275*temp - 35.75) * windSpeed^0.16
        return 35.74 + (0.6215 * temperature) 
               + ((0.4275 * temperature) - 35.75) * Math.pow(windSpeed, 0.16);
    }
}