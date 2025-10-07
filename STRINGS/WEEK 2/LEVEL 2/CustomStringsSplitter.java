import java.util.Scanner;

public class CustomStringSplitter {

    // Method to calculate length of the string without using .length()
    public static int getLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // End of string reached
        }
        return count;
    }

    // Method to split string into words using charAt() and space index tracking
    public static String[] customSplit(String str) {
        int length = getLength(str);
        int spaceCount = 0;

        // Count spaces to determine number of words
        for (int i = 0; i < length; i++) {
            if (str.charAt(i) == ' ') {
                spaceCount++;
            }
        }

        int[] spaceIndexes = new int[spaceCount + 2]; // +2 for start and end
        spaceIndexes[0] = -1;
        int index = 1;

        // Store space positions
        for (int i = 0; i < length; i++) {
            if (str.charAt(i) == ' ') {
                spaceIndexes[index++] = i;
            }
        }
        spaceIndexes[index] = length; // Mark end of last word

        // Extract words using spaceIndexes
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

    // Method to compare two string arrays
    public static boolean compareArrays(String[] arr1, String[] arr2) {
        if (arr1.length != arr2.length) return false;
        for (int i = 0; i < arr1.length; i++) {
            if (!arr1[i].equals(arr2[i])) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get input from user
        System.out.print("Enter a sentence: ");
        String input = scanner.nextLine();

        // Call built-in split
        String[] builtInSplit = input.split(" ");

        // Call custom split method
        String[] customSplit = customSplit(input);

        // Compare both arrays
        boolean isEqual = compareArrays(builtInSplit, customSplit);

        // Display results
        System.out.println("\nWords using built-in split():");
        for (String word : builtInSplit) {
            System.out.println(word);
        }

        System.out.println("\nWords using custom method:");
        for (String word : customSplit) {
            System.out.println(word);
        }

        System.out.println("\nAre both splits equal? " + isEqual);
    }
}
