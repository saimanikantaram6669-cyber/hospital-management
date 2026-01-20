package Miniproject;

import java.util.Scanner;

public class Driver {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Doctor[] doctors = {
            new Doctor(101, 56, "BHANU", "OPTHOMOLOGIST"),
            new Doctor(201, 38, "SARA", "CARDIOLOGIST"),
            new Doctor(301, 40, "MERCY", "NEUROLOGIST"),
            new Doctor(401, 43, "ROSHAN", "ANESTHECIAN"),
            new Doctor(501, 59, "PRADEEP", "GENERAL SURGEON")
        };

        Patient[] patients = {
            new Patient(1, 21, "VARUN", "var@gmail.com", "2021/01/13"),
            new Patient(2, 30, "ANUSHA", "anu@gmail.com", "2021/01/14"),
            new Patient(3, 49, "PRADEEP", "prade@gmail.com", "2021/01/17")
        };

        int choice;

        do {
            System.out.println("\n===== HOSPITAL MANAGEMENT =====");
            System.out.println("1. View All Doctors");
            System.out.println("2. View All Patients");
            System.out.println("3. View All Appointments");
            System.out.println("4. Consult a Doctor");
            System.out.println("5. Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    for (Doctor d : doctors) {
                        System.out.println(d);
                    }
                    break;

                case 2:
                case 3:
                    for (Patient p : patients) {
                        System.out.println(p);
                    }
                    break;

                case 4:
                    try {
                        System.out.println("Select Patient ID:");
                        int pid = sc.nextInt();

                        Patient selectedPatient = null;
                        for (Patient p : patients) {
                            if (p.id == pid) {
                                selectedPatient = p;
                                break;
                            }
                        }

                        System.out.println("Select Doctor ID:");
                        int did = sc.nextInt();

                        Doctor selectedDoctor = null;
                        for (Doctor d : doctors) {
                            if (d.getId() == did) {
                                selectedDoctor = d;
                                break;
                            }
                        }

                        if (selectedPatient != null && selectedDoctor != null) {
                            selectedPatient.consultDoctor(selectedDoctor);
                            System.out.println("Consultation successful!");
                        }

                    } catch (DuplicateAppointmentException e) {
                        System.out.println("Exception: " + e.getMessage());
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
