/**
 * Task 4: Distinguish local and instance variables using 'this' keyword
 * Input: Name: Anu, Age: 20
 * Expected Output: Student Name : Anu Age : 20
 */
public class ThisKeyword {
    public static void main(String[] args) {
        Person p = new Person("Anu", 20);
        p.display();
    }
}

class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name; 
        this.age = age;
    }

    public void display() {
        System.out.println("Student Name : " + name + " Age : " + age);
    }
}
