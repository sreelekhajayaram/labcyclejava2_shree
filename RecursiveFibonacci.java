/**
 * Task 16: Recursive program to find nth Fibonacci number
 * Input: 7
 * Expected Output: Fibonacci Number = 13
 */
public class RecursiveFibonacci {
    public static void main(String[] args) {
        System.out.println("Fibonacci Number = " + fib(7));
    }
    public static int fib(int n) {
        if (n <= 1) return n;
        if (n == 2) return 1;
        return fib(n - 1) + fib(n - 2);
    }
}
