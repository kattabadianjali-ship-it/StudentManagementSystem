import java.util.*;
public class Main{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        StudentManager manager=new StudentManager();
        while(true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1.Add Student");
            System.out.println("2.View Students");
            System.out.println("3.Search Student");
            System.out.println("4.Update Student");
            System.out.println("5.Delete Student");
            System.out.println("6.Exit");
            System.out.println("Enter your choice:");
            int choice=sc.nextInt();
         switch(choice) {
                case 1:
                    System.out.println("Enter Student ID: ");
                    int id=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter Student name: ");
                    String name=sc.nextLine();
                    System.out.println("Enter Student age: ");
                    int age=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter Student branch: ");
                    String branch=sc.nextLine();
                    Student s=new Student(id,name,age,branch);
                    manager.addStudent(s);
                    break;
                case 2:
                    manager.viewStudents();
                    break;
             case 3:
                 System.out.println("Enter Student ID to search:");
                 int searchid =sc.nextInt();
                 manager.searchStudent(searchid);
                 break;
             case 4:
                 System.out.println("Enter Student ID to update: ");
                 int updateid=sc.nextInt();
                 sc.nextLine();
                 System.out.println("Enter New Name: ");
                 String newName=sc.nextLine();
                 System.out.println("Enter New Age: ");
                 int newAge=sc.nextInt();
                 sc.nextLine();
                 System.out.println("Enter New Branch: ");
                 String newBranch=sc.nextLine();
                 manager.updateStudent(updateid,newName,newAge,newBranch);
                 break;
             case 5:
                 break;
                case 6:
                    System.out.println("Thank you!");
                return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}