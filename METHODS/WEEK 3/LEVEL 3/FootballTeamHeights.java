import java.util.Arrays;

public class FootballTeamHeights {
    
    public static void main(String[] args) {
        int[] heights = generatePlayerHeights(11);
        
        System.out.println("Player Heights: " + Arrays.toString(heights));
        System.out.printf("Shortest: %d cm\n", findShortestHeight(heights));
        System.out.printf("Tallest: %d cm\n", findTallestHeight(heights));
        System.out.printf("Mean: %.2f cm\n", calculateMeanHeight(heights));
    }

    // Generates array of 4-digit random heights (150-250 cm)
    public static int[] generatePlayerHeights(int size) {
        int[] heights = new int[size];
        for (int i = 0; i < size; i++) {
            heights[i] = (int)(Math.random() * 101) + 150; // 150-250 inclusive
        }
        return heights;
    }

    public static int calculateSum(int[] heights) {
        int sum = 0;
        for (int height : heights) {
            sum += height;
        }
        return sum;
    }

    public static double calculateMeanHeight(int[] heights) {
        return (double) calculateSum(heights) / heights.length;
    }

    public static int findShortestHeight(int[] heights) {
        int min = heights[0];
        for (int height : heights) {
            min = Math.min(min, height);
        }
        return min;
    }

    public static int findTallestHeight(int[] heights) {
        int max = heights[0];
        for (int height : heights) {
            max = Math.max(max, height);
        }
        return max;
    }
}
