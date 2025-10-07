public class AverageMarkCalculator {
    public static void main(String[] args) {
        int mathsMark = 94;
        int physicsMark = 95;
        int chemistryMark = 96;
        
        // Calculate the average
        double average = (mathsMark + physicsMark + chemistryMark) / 3.0;
        
        // Output the result
        System.out.println("Sam’s average mark in PCM is " + average);
    }
}