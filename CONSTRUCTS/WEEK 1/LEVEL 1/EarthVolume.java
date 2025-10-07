public class EarthVolume {
    public static void main(String[] args) {
        double radiusKm = 6378; // Radius of Earth in kilometers
        double radiusMiles = radiusKm * 0.621371; // Convert radius to miles
        double pi = Math.PI;

        // Calculate volume in cubic kilometers
        double volumeKm = (4.0 / 3.0) * pi * Math.pow(radiusKm, 3);

        // Calculate volume in cubic miles
        double volumeMiles = (4.0 / 3.0) * pi * Math.pow(radiusMiles, 3);

        System.out.printf("The volume of earth in cubic kilometers is %.2f and cubic miles is %.2f%n", volumeKm, volumeMiles);
    }
}