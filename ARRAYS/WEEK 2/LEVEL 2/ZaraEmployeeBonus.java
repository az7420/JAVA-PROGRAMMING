import java.util.Scanner;

public class ZaraEmployeeBonus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Constants for bonus rates
        final double HIGH_BONUS_RATE = 0.05; // 5% for >5 years
        final double LOW_BONUS_RATE = 0.02;  // 2% for <=5 years
        
        // Arrays to store employee data
        double[] salaries = new double[10];
        int[] yearsOfService = new int[10];
        
        // Arrays to store calculated values
        double[] bonuses = new double[10];
        double[] newSalaries = new double[10];
        
        // Variables for totals
        double totalBonus = 0;
        double totalOldSalary = 0;
        double totalNewSalary = 0;
        
        // Input loop
        for (int i = 0; i < 10; i++) {
            boolean validInput = false;
            
            while (!validInput) {
                try {
                    System.out.printf("Enter details for employee %d:\n", i + 1);
                    
                    System.out.print("Enter salary: ");
                    double salary = scanner.nextDouble();
                    if (salary <= 0) {
                        System.out.println("Salary must be a positive number. Please try again.");
                        continue;
                    }
                    
                    System.out.print("Enter years of service: ");
                    int years = scanner.nextInt();
                    if (years < 0) {
                        System.out.println("Years of service cannot be negative. Please try again.");
                        continue;
                    }
                    
                    // If we get here, input is valid
                    salaries[i] = salary;
                    yearsOfService[i] = years;
                    validInput = true;
                    
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter numeric values.");
                    scanner.nextLine(); // Clear the input buffer
                }
            }
        }
        
        // Calculation loop
        for (int i = 0; i < 10; i++) {
            double bonusRate = (yearsOfService[i] > 5) ? HIGH_BONUS_RATE : LOW_BONUS_RATE;
            bonuses[i] = salaries[i] * bonusRate;
            newSalaries[i] = salaries[i] + bonuses[i];
            
            // Update totals
            totalOldSalary += salaries[i];
            totalBonus += bonuses[i];
            totalNewSalary += newSalaries[i];
        }
        
        // Output results
        System.out.println("\nEmployee Bonus Report:");
        System.out.println("------------------------------------------------");
        System.out.printf("%-10s %-15s %-15s %-10s %-15s\n", 
                         "Employee", "Old Salary", "Years of Service", "Bonus", "New Salary");
        
        for (int i = 0; i < 10; i++) {
            System.out.printf("%-10d $%-14.2f %-15d $%-9.2f $%-14.2f\n", 
                            i + 1, salaries[i], yearsOfService[i], bonuses[i], newSalaries[i]);
        }
        
        System.out.println("\nSummary:");
        System.out.printf("Total Bonus Payout: $%.2f\n", totalBonus);
        System.out.printf("Total Old Salary: $%.2f\n", totalOldSalary);
        System.out.printf("Total New Salary: $%.2f\n", totalNewSalary);
        
        scanner.close();
    }
}