/**
 * Task 3: Constructor Overloading using Rectangle
 * Input: Length: 8, Breadth: 5
 * Expected Output: Rectangle 1 Area = 1 Rectangle 2 Area = 40
 */
public class RectangleArea {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(8, 5);
        System.out.println("Rectangle 1 Area = " + r1.getArea() + " Rectangle 2 Area = " + r2.getArea());
    }
}

class Rectangle {
    int length;
    int breadth;

    public Rectangle() {
        this.length = 1;
        this.breadth = 1;
    }

    public Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public int getArea() {
        return length * breadth;
    }
}
