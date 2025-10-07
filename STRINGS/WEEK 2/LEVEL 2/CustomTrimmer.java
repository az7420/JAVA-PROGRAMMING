import java.util.Scanner;

public class CustomTrimmer {

    // Method to find start and end index (non-space bounds)
    public static int[] findTrimBounds(String str) {
        int start = 0;
        int end = 0;

        // Find length without using length()
        int length = 0;
        try {
            while (true) {
                str.charAt(length);
                length++;
            }
        } catch (StringIndexOutOfBoundsException e) {}

        // Find first non-space character
        while (start < length) {
            if (str.charAt(start) != ' ') {
                break;
            }
            start++;
        }

        // Find last non-space character
        end = length - 1;
        while (end >= 0) {
            if (str.charAt(end) != ' ') {
                break;
            }
            end--;
        }

        return new int[]{start, end};
    }

    // Method to extract substring from start to end using charAt()
    public static String customSubstring(String str, int start, int end) {
        String result = "";
        for (int i = start; i <= end; i++) {
            result += str.charAt(i);
        }
        return result;
    }

    // Method to compare two strings using charAt()
    public static boolean customEquals(String str1, String str2) {
        int i = 0;
        try {
            while (true) {
                if (str1.charAt(i) != str2.charAt(i)) {
                    return false;
                }
                i++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            try {
                str1.charAt(i); // check if one string is longer
                return false;
            } catch (StringIndexOutOfBoundsException e1) {
                try {
                    str2.charAt(i); // check if the other string is longer
                    return false;
                } catch (StringIndexOutOfBoundsException e2) {
                    return true;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input
        System.out.print("Enter a string with leading and trailing spaces: ");
        String input = scanner.nextLine();

        // Step 1: Trim using custom logic
        int[] bounds = findTrimBounds(input);
        String trimmedCustom = customSubstring(input, bounds[0], bounds[1]);

        // Step 2: Use built-in trim()
        String trimmedBuiltIn = input.trim();

        // Step 3: Compare
        boolean isEqual = customEquals(trimmedCustom, trimmedBuiltIn);

        // Output
        System.out.println("\nCustom Trimmed String: '" + trimmedCustom + "'");
        System.out.println("Built-in Trimmed String: '" + trimmedBuiltIn + "'");
        System.out.println("Are both strings equal? " + isEqual);
    }
}
