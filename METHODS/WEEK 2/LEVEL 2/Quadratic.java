import java.util.Scanner;

public class Quadratic {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter coefficient a: ");
        double a = scanner.nextDouble();
        
        System.out.print("Enter coefficient b: ");
        double b = scanner.nextDouble();
        
        System.out.print("Enter coefficient c: ");
        double c = scanner.nextDouble();
        
        double[] roots = findQuadraticRoots(a, b, c);
        
        if (roots.length == 2) {
            System.out.printf("Two distinct roots: %.2f and %.2f", roots[0], roots[1]);
        } else if (roots.length == 1) {
            System.out.printf("Single repeated root: %.2f", roots[0]);
        } else {
            System.out.println("No real roots (complex solutions exist).");
        }
    }

    public static double[] findQuadraticRoots(double a, double b, double c) {
        double discriminant = Math.pow(b, 2) - (4 * a * c);

        if (discriminant > 0) {
            double sqrtVal = Math.sqrt(discriminant);
            double root1 = (-b + sqrtVal) / (2 * a);
            double root2 = (-b - sqrtVal) / (2 * a);
            return new double[]{root1, root2};
        } else if (discriminant == 0) {
            double root = -b / (2 * a);
            return new double[]{root};
        } else {
            return new double[0];
        }
    }
}
