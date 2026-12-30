import java.util.ArrayList;
import java.util.Collections;

class Student implements Comparable<Student> {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student s) {
        return Integer.compare(this.marks, s.marks);
    }
}

public class compare {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(1, "Harry", 80));
        students.add(new Student(2, "Ron", 90));
        students.add(new Student(3, "Hermione", 95));
        students.add(new Student(4, "Draco", 70));
        students.add(new Student(5, "Neville", 85));
        students.add(new Student(6, "Ginny", 75));
        students.add(new Student(7, "Luna", 65));

        Collections.sort(students);

        for (Student s : students) {
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }
    }
}    