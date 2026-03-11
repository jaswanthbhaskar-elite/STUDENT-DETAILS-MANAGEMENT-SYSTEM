import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully!");
    }

    public void viewStudents() {
        if(students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("ID | Name | Age | Course | Marks");

        for(Student s : students) {
            s.display();
        }
    }

    public void searchStudent(int id) {
        for(Student s : students) {
            if(s.id == id) {
                s.display();
                return;
            }
        }

        System.out.println("Student not found.");
    }

    public void sortStudents() {

        Collections.sort(students, new Comparator<Student>() {
            public int compare(Student s1, Student s2) {
                return s1.name.compareTo(s2.name);
            }
        });

        System.out.println("Students sorted by name.");
    }
}