/**
 * Task 5: Invoke Multiple Constructors using this()
 * Input: Name: Manu, Age: 21
 * Expected Output: Default Constructor Parameterized Constructor Name : Manu Age : 21
 */
public class ConstructorChaining {
    public static void main(String[] args) {
        new StudentChained("Manu", 21);
    }
}

class StudentChained {
    public StudentChained() {
        System.out.print("Default Constructor ");
    }

    public StudentChained(String name, int age) {
        this(); 
        System.out.println("Parameterized Constructor Name : " + name + " Age : " + age);
    }
}
