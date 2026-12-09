// Develop a Java program to simulate an Online Examination Result System using Enumerations and Autoboxing. Create an enumeration Result with values PASS, FAIL, and ABSENT. Create a class Student with members USN, Name, Marks, and Result Status. Accept the marks from the user and determine the result status based on the following criteria: Marks ≥ 40 – PASS, Marks < 40 – FAIL, and Marks = -1 – ABSENT. Store marks using wrapper objects and demonstrate autoboxing and unboxing while calculating and displaying the result.
import java.util.Scanner;

public class OnlineExamination {

    // Enumeration for result status
    enum Result {
        PASS,
        FAIL,
        ABSENT
    }

    // Student class
    static class Student {
        String usn;
        String name;
        Integer marks; // Wrapper object
        Result status;

        Student(String usn, String name, Integer marks) {
            this.usn = usn;
            this.name = name;
            this.marks = marks;
        }

        // Calculate result using autoboxing
        void calculateResult() {
            if (marks == null || marks == -1) {
                status = Result.ABSENT;
            } else {
                // Unboxing happens here automatically
                int m = marks; 
                if (m >= 40) {
                    status = Result.PASS;
                } else {
                    status = Result.FAIL;
                }
            }
        }

        // Display result using enum
        void displayResult() {
            System.out.println("USN: " + usn);
            System.out.println("Name: " + name);
            System.out.println("Marks: " + (marks == null ? "ABSENT" : marks));
            System.out.println("Result: " + status);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("--- Online Examination Result System ---");
        
        System.out.print("Enter USN: ");
        String usn = sc.nextLine();
        
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        
        System.out.print("Enter Marks (-1 for Absent): ");
        Integer marks;
        
        if (sc.hasNextInt()) {
            int m = sc.nextInt();
            marks = m; // Autoboxing
        } else {
            // Handle non-integer input
            sc.next(); // consume invalid input
            marks = null;
        }
        
        // Create student object
        Student student = new Student(usn, name, marks);
        
        // Calculate result (demonstrates autoboxing/unboxing)
        student.calculateResult();
        
        // Display result
        student.displayResult();
        
        sc.close();
    }
}
