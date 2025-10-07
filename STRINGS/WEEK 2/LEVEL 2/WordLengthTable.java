import java.util.Scanner;

public class WordLengthTable {

    // Method to get the length of a string without using .length()
    public static int getLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // Reached end of string
        }
        return count;
    }

    // Method to split string into words using charAt() (no split())
    public static String[] customSplit(String str) {
        int length = getLength(str);
        int spaceCount = 0;

        for (int i = 0; i < length; i++) {
            if (str.charAt(i) == ' ') {
                spaceCount++;
            }
        }

        int[] spaceIndexes = new int[spaceCount + 2]; // +2 for start and end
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

    // Method to convert word array into 2D String array with word and its length
    public static String[][] getWordsWithLengths(String[] words) {
        int wordCount = getLengthArray(words);
        String[][] wordLengthArray = new String[wordCount][2];

        for (int i = 0; i < wordCount; i++) {
            wordLengthArray[i][0] = words[i];
            wordLengthArray[i][1] = String.valueOf(getLength(words[i]));
        }

        return wordLengthArray;
    }

    // Helper to get length of String array (without using .length)
    public static int getLengthArray(String[] arr) {
        int count = 0;
        try {
            while (true) {
                String temp = arr[count];
                count++;
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            // Reached end
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get input from user
        System.out.print("Enter a sentence: ");
        String input = scanner.nextLine();

        // Custom split
        String[] words = customSplit(input);

        // Get 2D array of words and lengths
        String[][] result = getWordsWithLengths(words);

        // Display results in tabular format
        System.out.printf("\n%-15s %-10s\n", "Word", "Length");
        System.out.println("---------------------------");
        for (int i = 0; i < result.length; i++) {
            String word = result[i][0];
            int len = Integer.parseInt(result[i][1]);  // convert String to int
            System.out.printf("%-15s %-10d\n", word, len);
        }
    }
}
