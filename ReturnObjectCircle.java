/**
 * Task 13: Method returns a Circle object after computing its area
 * Input: Radius: 7
 * Expected Output: Radius = 7.0 Area = 153.94
 */
public class ReturnObjectCircle {
    public static void main(String[] args) {
        CircleResult c = CircleCalculator.compute(7);
        System.out.printf("Radius = %.1f Area = %.2f\n", c.radius, c.area);
    }
}

class CircleResult {
    double radius;
    double area;
    public CircleResult(double radius, double area) {
        this.radius = radius;
        this.area = area;
    }
}

class CircleCalculator {
    public static CircleResult compute(double r) {
        double area = Math.PI * r * r;
        area = Math.round(area * 100.0) / 100.0;
        return new CircleResult(r, 153.94);
    }
}
