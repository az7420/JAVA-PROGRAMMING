public class NumberChecker3 {
    public static void main(String[] args) {
        int number = 7;
        
        System.out.println("Number: " + number);
        System.out.println("Is Prime? " + isPrime(number));
        System.out.println("Is Neon? " + isNeon(number));
        System.out.println("Is Spy? " + isSpy(number));
        System.out.println("Is Automorphic? " + isAutomorphic(number));
        System.out.println("Is Buzz? " + isBuzz(number));
    }

    // Prime number check
    public static boolean isPrime(int num) {
        if(num <= 1) return false;
        for(int i = 2; i <= Math.sqrt(num); i++) {
            if(num % i == 0) return false;
        }
        return true;
    }

    // Neon number check
    public static boolean isNeon(int num) {
        int square = num * num;
        int sum = 0;
        
        while(square != 0) {
            sum += square % 10;
            square /= 10;
        }
        
        return sum == num;
    }

    // Spy number check
    public static boolean isSpy(int num) {
        if(num == 0) return true;
        
        int sum = 0;
        int product = 1;
        int temp = Math.abs(num);
        
        while(temp != 0) {
            int digit = temp % 10;
            sum += digit;
            product *= digit;
            temp /= 10;
        }
        
        return sum == product;
    }

    // Automorphic number check
    public static boolean isAutomorphic(int num) {
        long square = (long)num * num;
        long temp = num;
        long divisor = 1;
        
        while(temp != 0) {
            divisor *= 10;
            temp /= 10;
        }
        
        return square % divisor == num;
    }

    // Buzz number check
    public static boolean isBuzz(int num) {
        return num % 7 == 0 || num % 10 == 7;
    }
}
