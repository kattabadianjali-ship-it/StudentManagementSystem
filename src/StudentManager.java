import java.util.ArrayList;
public class StudentManager {
    ArrayList<Student> students=new ArrayList<>();
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }
    public void viewStudents() {
        if(students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for(Student s:students) {
            s.display();
        }
    }
    public void searchStudent(int id) {
        for(Student s:students) {
            if(s.id==id) {
                s.display();
                return;
            }
        }
        System.out.println("Student not found!");
    }
    public void deleteStudent(int id) {
        for(int i=0;i<students.size();i++) {
            if(students.get(i).id==id) {
                students.remove(i);
                System.out.println("Student deleted successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }
    public void updateStudent(int id,String name,int age, String branch) {
        for(Student s: students) {
            if(s.id==id) {
                s.name=name;
                s.age=age;
                s.branch=branch;
                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }
}
