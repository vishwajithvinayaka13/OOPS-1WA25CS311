// Develop a Java program to simulate a College Placement Registration System. Create a class Student with members USN, Name, Branch, and CGPA. Store all student records in an ArrayList and maintain a HashMap with USN as the key and the corresponding Student object as the value. Implement operations to register students, search by USN, remove records, and display all registered students using an Iterator.

import java.util.*;

class Student {
    String usn;
    String name;
    String branch;
    double cgpa;

    public Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    @Override
    public String toString() {
        return "USN: " + usn + ", Name: " + name + ", Branch: " + branch + ", CGPA: " + cgpa;
    }
}

public class CollegePlacementSystem {
    public static void main(String[] args) {
        ArrayList<Student> studentList = new ArrayList<>();
        HashMap<String, Student> studentMap = new HashMap<>();

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nCollege Placement Registration System");
            System.out.println("1. Register Student");
            System.out.println("2. Search Student by USN");
            System.out.println("3. Remove Student Record");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = scanner.nextLine();
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Branch: ");
                    String branch = scanner.nextLine();
                    System.out.print("Enter CGPA: ");
                    double cgpa = scanner.nextDouble();

                    Student student = new Student(usn, name, branch, cgpa);
                    studentList.add(student);
                    studentMap.put(usn, student);
                    System.out.println("Student registered successfully!");
                    break;

                case 2:
                    System.out.print("Enter USN to search: ");
                    String searchUsn = scanner.nextLine();
                    Student foundStudent = studentMap.get(searchUsn);
                    if (foundStudent != null) {
                        System.out.println("Student found: " + foundStudent);
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter USN to remove: ");
                    String removeUsn = scanner.nextLine();
                    if (studentMap.containsKey(removeUsn)) {
                        studentMap.remove(removeUsn);
                        // Also remove from ArrayList to keep them in sync
                        studentList.removeIf(s -> s.usn.equals(removeUsn));
                        System.out.println("Student removed successfully!");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    if (studentList.isEmpty()) {
                        System.out.println("No students registered yet.");
                    } else {
                        System.out.println("\nRegistered Students:");
                        Iterator<Student> iterator = studentList.iterator();
                        while (iterator.hasNext()) {
                            System.out.println(iterator.next());
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting the system. Thank you!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}