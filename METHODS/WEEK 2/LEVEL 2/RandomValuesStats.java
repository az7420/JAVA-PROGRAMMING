import java.util.Arrays;

public class RandomValuesStats {

    public static void main(String[] args) {
        int size = 5;
        
        // Generate array of 5 four-digit random numbers
        int[] randomNumbers = generate4DigitRandomArray(size);
        
        // Print generated numbers
        System.out.println("Generated 4-digit random numbers: " + Arrays.toString(randomNumbers));
        
        // Find average, min, and max
        double[] stats = findAverageMinMax(randomNumbers);
        
        System.out.printf("Average: %.2f\n", stats[0]);
        System.out.println("Minimum: " + (int)stats[1]);
        System.out.println("Maximum: " + (int)stats[2]);
    }

    // Generates an array of 'size' 4-digit random integers (1000 to 9999)
    public static int[] generate4DigitRandomArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            // Math.random() generates double in [0.0, 1.0)
            // Scale to 9000 and shift by 1000 to get [1000, 9999]
            arr[i] = (int)(Math.random() * 9000) + 1000;
        }
        return arr;
    }

    // Finds average, min, and max of the given array
    // Returns double array: [average, min, max]
    public static double[] findAverageMinMax(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return new double[0]; // empty array if input invalid
        }

        int min = numbers[0];
        int max = numbers[0];
        int sum = 0;

        for (int num : numbers) {
            min = Math.min(min, num);
            max = Math.max(max, num);
            sum += num;
        }

        double average = (double) sum / numbers.length;
        return new double[]{average, min, max};
    }
}
