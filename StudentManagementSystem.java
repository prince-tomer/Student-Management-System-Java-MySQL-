import java.util.*;

public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();
        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter name: ");
                    String name = sc.next();
                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    System.out.print("Enter course: ");
                    String course = sc.next();
                    System.out.print("Enter marks: ");
                    int marks = sc.nextInt();
                    dao.addStudent(new Student(name, age, course, marks));
                }
                case 2 -> {
                    List<Student> list = dao.getAllStudents();
                    System.out.println("\n--- Student List ---");
                    for (Student s : list) {
                        System.out.println(s);
                    }
                }
                case 3 -> {
                    System.out.print("Enter Student ID to update: ");
                    int id = sc.nextInt();
                    System.out.print("Enter new name: ");
                    String name = sc.next();
                    System.out.print("Enter new age: ");
                    int age = sc.nextInt();
                    System.out.print("Enter new course: ");
                    String course = sc.next();
                    System.out.print("Enter new marks: ");
                    int marks = sc.nextInt();
                    dao.updateStudent(id, name, age, course, marks);
                }
                case 4 -> {
                    System.out.print("Enter Student ID to delete: ");
                    int id = sc.nextInt();
                    dao.deleteStudent(id);
                }
                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("⚠️ Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}
