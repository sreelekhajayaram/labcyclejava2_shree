/**
 * Task 17: Access control using private data members and public getters/setters
 * Input: Name: Maya, Age: 19
 * Expected Output: Student Name : Maya Age : 19
 */
public class AccessControl {
    public static void main(String[] args) {
        EncapsulatedStudent s = new EncapsulatedStudent();
        s.setName("Maya");
        s.setAge(19);
        System.out.println("Student Name : " + s.getName() + " Age : " + s.getAge());
    }
}

class EncapsulatedStudent {
    private String name;
    private int age;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}
