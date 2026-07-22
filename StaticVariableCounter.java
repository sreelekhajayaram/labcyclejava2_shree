/**
 * Task 18: Static variable that counts total number of objects created
 * Expected Output: Objects Created : 3
 */
public class StaticVariableCounter {
    public static void main(String[] args) {
        new CounterObject();
        new CounterObject();
        new CounterObject();
        System.out.println("Objects Created : " + CounterObject.count);
    }
}

class CounterObject {
    public static int count = 0;
    public CounterObject() {
        count++;
    }
}
