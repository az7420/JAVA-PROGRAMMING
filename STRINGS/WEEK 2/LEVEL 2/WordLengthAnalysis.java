import java.util.Scanner;

public class WordLengthAnalysis {

    // Method to find length of a string without using length()
    public static int getLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // End of string
        }
        return count;
    }

    // Method to split string into words without using split()
    public static String[] customSplit(String str) {
        int length = getLength(str);
        int spaceCount = 0;

        for (int i = 0; i < length; i++) {
            if (str.charAt(i) == ' ') {
                spaceCount++;
            }
        }

        int[] spaceIndexes = new int[spaceCount + 2];
        spaceIndexes[0] = -1;
        int index = 1;

        for (int i = 0; i < length; i++) {
            if (str.charAt(i) == ' ') {
                spaceIndexes[index++] = i;
            }
        }

        spaceIndexes[index] = length;

        String[] words = new String[spaceCount + 1];
        for (int i = 0; i < words.length; i++) {
            String word = "";
            for (int j = spaceIndexes[i] + 1; j < spaceIndexes[i + 1]; j++) {
                word += str.charAt(j);
            }
            words[i] = word;
        }

        return words;
    }

    // Method to create a 2D array of words and their lengths
    public static String[][] getWordsWithLengths(String[] words) {
        int wordCount = getArrayLength(words);
        String[][] wordLengthArray = new String[wordCount][2];

        for (int i = 0; i < wordCount; i++) {
            wordLengthArray[i][0] = words[i];
            wordLengthArray[i][1] = String.valueOf(getLength(words[i]));
        }

        return wordLengthArray;
    }

    // Helper to get array length without using .length
    public static int getArrayLength(String[] arr) {
        int count = 0;
        try {
            while (true) {
                String temp = arr[count];
                count++;
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            // End of array
        }
        return count;
    }

    // Method to find indexes of shortest and longest words
    public static int[] findShortestAndLongest(String[][] wordData) {
        int minIndex = 0;
        int maxIndex = 0;

        int minLength = Integer.parseInt(wordData[0][1]);
        int maxLength = Integer.parseInt(wordData[0][1]);

        for (int i = 1; i < wordData.length; i++) {
            int length = Integer.parseInt(wordData[i][1]);
            if (length < minLength) {
                minLength = length;
                minIndex = i;
            }
            if (length > maxLength) {
                maxLength = length;
                maxIndex = i;
            }
        }

        return new int[] {minIndex, maxIndex};
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input
        System.out.print("Enter a sentence: ");
        String input = scanner.nextLine();

        // Split into words
        String[] words = customSplit(input);

        // Get words with lengths
        String[][] wordData = getWordsWithLengths(words);

        // Find shortest and longest
        int[] result = findShortestAndLongest(wordData);
        int minIndex = result[0];
        int maxIndex = result[1];

        // Display result
        System.out.println("\nWords and their lengths:");
        System.out.printf("%-15s %-10s\n", "Word", "Length");
        System.out.println("-------------------------------");
        for (String[] row : wordData) {
            System.out.printf("%-15s %-10d\n", row[0], Integer.parseInt(row[1]));
        }

        System.out.println("\nShortest word: " + wordData[minIndex][0] +
                           " (Length: " + wordData[minIndex][1] + ")");
        System.out.println("Longest word: " + wordData[maxIndex][0] +
                           " (Length: " + wordData[maxIndex][1] + ")");
    }
}
