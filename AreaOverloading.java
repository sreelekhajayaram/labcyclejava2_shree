/**
 * Task 9: Overload method area() for square and rectangle
 * Input: Side: 6, Length: 8, Breadth: 4
 * Expected Output: Area of Square = 36 Area of Rectangle = 32
 */
public class AreaOverloading {
    public static void main(String[] args) {
        ShapeArea sa = new ShapeArea();
        sa.area(6);
        sa.area(8, 4);
        System.out.println();
    }
}

class ShapeArea {
    public void area(int side) {
        System.out.print("Area of Square = " + (side * side) + " ");
    }
    public void area(int length, int breadth) {
        System.out.print("Area of Rectangle = " + (length * breadth));
    }
}
