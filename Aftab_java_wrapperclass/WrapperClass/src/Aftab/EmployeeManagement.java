package Aftab;
import java.io.*;
import java.util.*;

public class EmployeeManagement {
    private static final String FILE_NAME = "employees.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1: addEmployee(sc); break;
                case 2: displayEmployees(); break;
                case 3: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 3);
        sc.close();
    }

    private static void addEmployee(Scanner sc) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            System.out.print("Enter ID: ");
            int id = sc.nextInt(); sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Designation: ");
            String des = sc.nextLine();
            System.out.print("Enter Salary: ");
            double sal = sc.nextDouble();
            bw.write(id + "," + name + "," + des + "," + sal);
            bw.newLine();
            System.out.println("Employee added!");
        } catch (Exception e) { e.printStackTrace(); }
    }

    private static void displayEmployees() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            System.out.println("\n--- Employees ---");
            while ((line = br.readLine()) != null) System.out.println(line);
        } catch (FileNotFoundException e) {
            System.out.println("No employees found.");
        } catch (Exception e) { e.printStackTrace(); }
    }
}

