/**
 * Task 8: Overload method display() for int, double, string
 * Input: Integer: 10, Double: 25.6, String: Java
 * Expected Output: Integer : 10 Double : 25.6 String : Java
 */
public class MethodOverloading {
    public static void main(String[] args) {
        OverloadDisplay od = new OverloadDisplay();
        od.display(10);
        od.display(25.6);
        od.display("Java");
        System.out.println();
    }
}

class OverloadDisplay {
    public void display(int i) {
        System.out.print("Integer : " + i + " ");
    }
    public void display(double d) {
        System.out.print("Double : " + d + " ");
    }
    public void display(String s) {
        System.out.print("String : " + s);
    }
}
