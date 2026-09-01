class Task2Student {
    protected int rollNo;
    protected String name;
    protected int marks;

    Task2Student(int rollNo, String name, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    void displayStudent() {
        System.out.println("Student Details");
        System.out.println("---------------");
        System.out.println("Roll No : " + rollNo);
        System.out.println("Name    : " + name);
        System.out.println("Marks   : " + marks);
    }
}

class Task2PGStudent extends Task2Student {
    String specialization;
    int semester;

    Task2PGStudent(int rollNo, String name, int marks,
                   String specialization, int semester) {
        super(rollNo, name, marks);
        this.specialization = specialization;
        this.semester = semester;
    }

    void displayPGStudent() {
        displayStudent();

        System.out.println();
        System.out.println("PG Student Details");
        System.out.println("------------------");
        System.out.println("Specialization : " + specialization);
        System.out.println("Semester       : " + semester);
    }
}

class Task2Main {
    public static void main(String[] args) {

        Task2PGStudent p = new Task2PGStudent(
                21,
                "Neha",
                89,
                "AI & ML",
                2
        );

        p.displayPGStudent();
    }
}