/**
 * Task 14: Recursive program to calculate factorial
 * Input: 5
 * Expected Output: Factorial = 120
 */
public class RecursiveFactorial {
    public static void main(String[] args) {
        System.out.println("Factorial = " + factorial(5));
    }
    public static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }
}
