import java.util.Arrays;

public class OTPGenerator {
    public static void main(String[] args) {
        int[] otpArray = new int[10];
        
        // Generate 10 OTPs
        for(int i = 0; i < 10; i++) {
            otpArray[i] = generateOTP();
        }
        
        System.out.println("Generated OTPs:");
        System.out.println(Arrays.toString(otpArray));
        
        boolean areUnique = validateUniqueness(otpArray);
        System.out.println("All OTPs are unique? " + areUnique);
        
        if(!areUnique) {
            System.out.println("Warning: Duplicate OTPs detected!");
        }
    }

    // Generate 6-digit OTP
    public static int generateOTP() {
        // Math.random() generates 0.0 (inclusive) to 1.0 (exclusive)
        // Multiply by 900000 gives 0 to 899999.999
        // Add 100000 to get 100000 to 999999.999
        // Cast to int truncates decimal part
        return (int)(Math.random() * 900000) + 100000;
    }

    // Validate all OTPs are unique
    public static boolean validateUniqueness(int[] otps) {
        for(int i = 0; i < otps.length; i++) {
            for(int j = i + 1; j < otps.length; j++) {
                if(otps[i] == otps[j]) {
                    return false;
                }
            }
        }
        return true;
    }
}
