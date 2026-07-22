/**
 * Task 12: Method returns a Student object
 * Input: Name: Arun, Mark: 87
 * Expected Output: Student Name : Arun Mark : 87
 */
public class ReturnObjectStudent {
    public static void main(String[] args) {
        ReportCard rc = StudentFactory.createReport("Arun", 87);
        System.out.println("Student Name : " + rc.name + " Mark : " + rc.mark);
    }
}

class ReportCard {
    String name;
    int mark;
    public ReportCard(String name, int mark) {
        this.name = name;
        this.mark = mark;
    }
}

class StudentFactory {
    public static ReportCard createReport(String name, int mark) {
        return new ReportCard(name, mark);
    }
}
