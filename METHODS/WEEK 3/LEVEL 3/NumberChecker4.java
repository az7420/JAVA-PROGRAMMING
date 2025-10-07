import java.util.Arrays;
import java.util.ArrayList;

public class NumberChecker {
    public static void main(String[] args) {
        int number = 28;
        
        System.out.println("Number: " + number);
        
        int[] factors = getFactors(number);
        System.out.println("Factors: " + Arrays.toString(factors));
        
        System.out.println("Greatest factor: " + getGreatestFactor(factors));
        System.out.println("Sum of factors: " + sumOfFactors(factors));
        System.out.println("Product of factors: " + productOfFactors(factors));
        System.out.println("Product of cubed factors: " + productOfCubedFactors(factors));
        
        System.out.println("Is perfect number? " + isPerfectNumber(number));
        System.out.println("Is abundant number? " + isAbundantNumber(number));
        System.out.println("Is deficient number? " + isDeficientNumber(number));
        System.out.println("Is strong number? " + isStrongNumber(number));
    }

    // Get factors (excluding number itself)
    public static int[] getFactors(int num) {
        if(num == 0) return new int[0];
        
        ArrayList<Integer> tempFactors = new ArrayList<>();
        for(int i = 1; i <= num/2; i++) {
            if(num % i == 0) {
                tempFactors.add(i);
            }
        }
        
        int[] factors = new int[tempFactors.size()];
        for(int i = 0; i < factors.length; i++) {
            factors[i] = tempFactors.get(i);
        }
        return factors;
    }

    public static int getGreatestFactor(int[] factors) {
        if(factors.length == 0) return 0;
        return factors[factors.length - 1];
    }

    public static int sumOfFactors(int[] factors) {
        int sum = 0;
        for(int factor : factors) {
            sum += factor;
        }
        return sum;
    }

    public static long productOfFactors(int[] factors) {
        long product = 1;
        for(int factor : factors) {
            product *= factor;
        }
        return product;
    }

    public static double productOfCubedFactors(int[] factors) {
        double product = 1;
        for(int factor : factors) {
            product *= Math.pow(factor, 3);
        }
        return product;
    }

    public static boolean isPerfectNumber(int num) {
        if(num <= 1) return false;
        return sumOfFactors(getFactors(num)) == num;
    }

    public static boolean isAbundantNumber(int num) {
        if(num <= 1) return false;
        return sumOfFactors(getFactors(num)) > num;
    }

    public static boolean isDeficientNumber(int num) {
        if(num <= 1) return true;
        return sumOfFactors(getFactors(num)) < num;
    }

    public static boolean isStrongNumber(int num) {
        if(num <= 0) return false;
        
        int temp = num;
        int sum = 0;
        
        while(temp != 0) {
            int digit = temp % 10;
            sum += factorial(digit);
            temp /= 10;
        }
        
        return sum == num;
    }

    private static int factorial(int n) {
        if(n == 0) return 1;
        int result = 1;
        for(int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
