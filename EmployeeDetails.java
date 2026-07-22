/**
 * Task 2: Employee Parameterized Constructor
 * Input: Name: Rahul, Salary: 35000
 * Expected Output: Employee Name : Rahul Employee Salary : 35000.0
 */
public class EmployeeDetails {
    public static void main(String[] args) {
        Employee emp = new Employee("Rahul", 35000.0);
        emp.display();
    }
}

class Employee {
    String name;
    double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public void display() {
        System.out.println("Employee Name : " + name + " Employee Salary : " + salary);
    }
}
