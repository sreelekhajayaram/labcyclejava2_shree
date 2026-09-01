/**
 * Task 2: Employee Parameterized Constructor
 * Input: Name: Rahul, Salary: 35000
 * Expected Output:
 * Employee Name : Rahul
 * Employee Salary : 35000.0
 */

class Task2Employee {

    String name;
    double salary;

    Task2Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("Employee Name : " + name);
        System.out.println("Employee Salary : " + salary);
    }
}

class EmployeeDetails {

    public static void main(String[] args) {

        Task2Employee emp = new Task2Employee("Rahul", 35000.0);

        emp.display();
    }
}