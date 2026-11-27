
class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public Student() {
    }

    public Student(int marks, String name) {
        this.marks = marks;
        this.name = name;
    }
}

public class livecoding {
    public static void main(String[] args) {
        Student student = new Student("Student", 20);
        System.out.println(student.name + " " + student.marks);
        Student student1 = new Student("Student1", 70);
        System.out.println(student1.name + " " + student1.marks);
        Student student2 = new Student("Student2", 10);
        System.out.println(student2.name + " " + student2.marks);
        Student student3 = new Student("Student3", 53);
        System.out.println(student3.name + " " + student3.marks);
        Student student4 = new Student("Student4", 99);
        System.out.println(student4.name + " " + student4.marks);
    }
}
