// Develop a Java program to simulate a Hospital Patient Record System using Generics. Create a generic class PatientRecord<T1, T2> where T1 represents the Patient ID and T2 represents the Doctor Assigned. Include methods addRecord(T1 patientID, T2 doctorAssigned) to store patient details and displayRecord() to display the stored records. In the main method, use BufferedReader to accept input from the user. Demonstrate the generic class by creating a PatientRecord<String, String> object to store an alphanumeric Patient ID and Doctor Name, and a PatientRecord<String, String> object to store a numeric Patient ID entered as a string and Doctor Name. Store the entered details using the generic methods and display all patient records.

import java.io.*;

// Generic class for patient records
class PatientRecord<T1, T2> {
    private T1 patientID;
    private T2 doctorAssigned;

    // Method to add patient details
    void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
        System.out.println("Record added: Patient ID=" + patientID + ", Doctor=" + doctorAssigned);
    }

    // Method to display stored records
    void displayRecord() {
        System.out.println("Patient ID: " + patientID + ", Doctor: " + doctorAssigned);
    }
}

// Main class to demonstrate the application
public class main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("--- Hospital Patient Record System using Generics ---");

        // Create generic object for alphanumeric patient ID
        PatientRecord<String, String> record1 = new PatientRecord<>();

        System.out.println("\nEnter Patient 1 details (alphanumeric ID): ");
        System.out.print("Enter Patient ID: ");
        String patientID1 = br.readLine();

        System.out.print("Enter Doctor Assigned: ");
        String doctor1 = br.readLine();

        record1.addRecord(patientID1, doctor1);

        // Create generic object for numeric patient ID (entered as string)
        PatientRecord<String, String> record2 = new PatientRecord<>();

        System.out.println("\nEnter Patient 2 details (numeric ID entered as string): ");
        System.out.print("Enter Patient ID: ");
        String patientID2 = br.readLine();

        System.out.print("Enter Doctor Assigned: ");
        String doctor2 = br.readLine();

        record2.addRecord(patientID2, doctor2);

        System.out.println("\n--- Displaying All Patient Records ---");

        System.out.println("Patient 1:");
        record1.displayRecord();

        System.out.println("Patient 2:");
        record2.displayRecord();

        br.close();
    }
}