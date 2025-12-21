package practice_java;

class StudentInfo {

    int id;
    String name;
    double marks;

    void setData(int i, String n, double m) {
        id = i;
        name = n;
        marks = m;
    }

    void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("----------------------");
    }
}

public class Student {

    public static void main(String[] args) {

        StudentInfo s1 = new StudentInfo();
        StudentInfo s2 = new StudentInfo();

        s1.setData(101, "Rahul", 85.5);
        s2.setData(102, "Harish", 90.0);

        s1.display();
        s2.display();
    }
}
