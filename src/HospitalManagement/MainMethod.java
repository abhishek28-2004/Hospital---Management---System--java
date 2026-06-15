package HospitalManagement;

import HospitalManagementProject.Appointment;
import HospitalManagementProject.Doctor;
import HospitalManagementProject.Patient;

import java.util.ArrayList;
import java.util.Scanner;

public class MainMethod {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Patient> patients = new ArrayList<>();
        ArrayList<Doctor> doctors = new ArrayList<>();
        ArrayList<Appointment> appointments = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== Hospital Management System =====");
            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. Schedule Appointment");
            System.out.println("4. View Patients");
            System.out.println("5. View Doctors");
            System.out.println("6. View Appointments");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient Name: ");
                    String patientName = scanner.nextLine();

                    System.out.print("Enter Gender: ");
                    String gender = scanner.nextLine();

                    System.out.print("Enter Age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    Patient patient = new Patient(patientName, gender, age);
                    patients.add(patient);

                    System.out.println("Patient added successfully.");
                    break;

                case 2:
                    System.out.print("Enter Doctor Name: ");
                    String doctorName = scanner.nextLine();

                    System.out.print("Enter Speciality: ");
                    String speciality = scanner.nextLine();

                    Doctor doctor = new Doctor(doctorName, speciality);
                    doctors.add(doctor);

                    System.out.println("Doctor added successfully.");
                    break;

                case 3:
                    System.out.println("Schedule Appointment feature coming soon.");
                    break;

                case 4:
                    System.out.println("\n----- Patients -----");

                    if (patients.isEmpty()) {
                        System.out.println("No patients found.");
                    } else {
                        for (Patient p : patients) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 5:
                    System.out.println("\n----- Doctors -----");

                    if (doctors.isEmpty()) {
                        System.out.println("No doctors found.");
                    } else {
                        for (Doctor d : doctors) {
                            System.out.println(d);
                        }
                    }
                    break;

                case 6:
                    System.out.println("\n----- Appointments -----");

                    if (appointments.isEmpty()) {
                        System.out.println("No appointments found.");
                    } else {
                        for (Appointment a : appointments) {
                            System.out.println(a);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Thank you for using Hospital Management System.");
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);

        scanner.close();
    }
}