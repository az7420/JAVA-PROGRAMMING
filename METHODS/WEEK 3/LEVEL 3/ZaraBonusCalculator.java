import java.util.Random;
import java.text.DecimalFormat;

public class ZaraBonusCalculator {
    public static void main(String[] args) {
        // Create a 2D array to store employee data: [salary, years of service]
        double[][] employeeData = generateEmployeeData(10);
        
        // Calculate bonuses and new salaries
        double[][] updatedData = calculateBonuses(employeeData);
        
        // Calculate totals
        double[] totals = calculateTotals(employeeData, updatedData);
        
        // Display results in tabular format
        displayResults(employeeData, updatedData, totals);
    }
    
    /**
     * Generates random employee data (salary and years of service)
     * @param numEmployees Number of employees to generate data for
     * @return 2D array of employee data [salary, years of service]
     */
    public static double[][] generateEmployeeData(int numEmployees) {
        Random random = new Random();
        double[][] data = new double[numEmployees][2];
        
        for (int i = 0; i < numEmployees; i++) {
            // Generate 5-digit salary (between 20000 and 100000)
            data[i][0] = 20000 + random.nextInt(80001);
            // Generate years of service (between 1 and 10)
            data[i][1] = 1 + random.nextInt(10);
        }
        
        return data;
    }
    
    /**
     * Calculates bonuses and new salaries based on years of service
     * @param employeeData 2D array of employee data [salary, years of service]
     * @return 2D array with [new salary, bonus amount]
     */
    public static double[][] calculateBonuses(double[][] employeeData) {
        double[][] updatedData = new double[employeeData.length][2];
        
        for (int i = 0; i < employeeData.length; i++) {
            double salary = employeeData[i][0];
            double years = employeeData[i][1];
            double bonusRate = (years > 5) ? 0.05 : 0.02;
            
            double bonus = salary * bonusRate;
            double newSalary = salary + bonus;
            
            updatedData[i][0] = newSalary;
            updatedData[i][1] = bonus;
        }
        
        return updatedData;
    }
    
    /**
     * Calculates totals for old salary, new salary, and bonus amounts
     * @param employeeData Original employee data
     * @param updatedData Updated data with new salary and bonus
     * @return Array with [totalOldSalary, totalNewSalary, totalBonus]
     */
    public static double[] calculateTotals(double[][] employeeData, double[][] updatedData) {
        double[] totals = new double[3];
        
        for (int i = 0; i < employeeData.length; i++) {
            totals[0] += employeeData[i][0];  // Old salary
            totals[1] += updatedData[i][0];   // New salary
            totals[2] += updatedData[i][1];   // Bonus
        }
        
        return totals;
    }
    
    /**
     * Displays the results in a tabular format
     * @param employeeData Original employee data
     * @param updatedData Updated data with new salary and bonus
     * @param totals Calculated totals
     */
    public static void displayResults(double[][] employeeData, double[][] updatedData, double[] totals) {
        DecimalFormat df = new DecimalFormat("#,##0.00");
        
        System.out.println("\nZara Employee Bonus Report (10 Year Anniversary)");
        System.out.println("------------------------------------------------------------");
        System.out.println("Emp ID\tOld Salary\tYears\tBonus Rate\tBonus\t\tNew Salary");
        System.out.println("------------------------------------------------------------");
        
        for (int i = 0; i < employeeData.length; i++) {
            double years = employeeData[i][1];
            String bonusRate = (years > 5) ? "5%" : "2%";
            
            System.out.printf("%d\t%s\t%.0f\t%s\t\t%s\t%s%n",
                i + 1,
                df.format(employeeData[i][0]),
                employeeData[i][1],
                bonusRate,
                df.format(updatedData[i][1]),
                df.format(updatedData[i][0]));
        }
        
        System.out.println("------------------------------------------------------------");
        System.out.printf("TOTALS\t%s\t\t\t\t%s\t%s%n",
            df.format(totals[0]),
            df.format(totals[2]),
            df.format(totals[1]));
        System.out.println("------------------------------------------------------------");
    }
}