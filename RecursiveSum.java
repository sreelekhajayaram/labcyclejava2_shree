/**
 * Task 15: Recursive program to calculate the sum of first n natural numbers
 * Input: 10
 * Expected Output: Sum = 55
 */
public class RecursiveSum {
    public static void main(String[] args) {
        System.out.println("Sum = " + sum(10));
    }
    public static int sum(int n) {
        if (n <= 1) return n;
        return n + sum(n - 1);
    }
}
