/**
 * Task 20: Final keyword constant PI and circle area
 * Input: Radius: 5
 * Expected Output: Area = 78.54
 */
public class FinalKeywordConstant {
    public static void main(String[] args) {
        final double PI = 3.141592653589793;
        int radius = 5;
        double area = PI * radius * radius;
        System.out.printf("Area = %.2f\n", area);
    }
}
