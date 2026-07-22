/**
 * Task 10: Pass an object to a method to display details
 * Input: Name: Neha, Roll No: 25
 * Expected Output: Student Name : Neha Roll No : 25
 */
public class PassObject {
    public static void main(String[] args) {
        StudentRecord student = new StudentRecord("Neha", 25);
        DisplayUtils.show(student);
    }
}

class StudentRecord {
    String name;
    int rollNo;
    public StudentRecord(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }
}

class DisplayUtils {
    public static void show(StudentRecord s) {
        System.out.println("Student Name : " + s.name + " Roll No : " + s.rollNo);
    }
}
