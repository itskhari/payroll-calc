package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;


public class PayrollApp {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter the employee file name: ");
//        String filename = sc.nextLine();

        try {
            FileReader fileReader = new FileReader("src/employees.csv");
            BufferedReader bufReader = new BufferedReader(fileReader);

            String line = bufReader.readLine();

            while ((line = bufReader.readLine()) != null) {
                String[] parts = line.split("\\|");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                double hoursWorked = Double.parseDouble(parts[2]);
                double payRate = Double.parseDouble(parts[3]);

                Employee worker = new Employee(id, name, hoursWorked, payRate);

                System.out.printf("ID: %d | Name: %s | Gross Pay: $%.2f%n",
                        worker.getEmployeeID(),
                        worker.getName(),
                        worker.getGrossPay());
            }

            bufReader.close();
        }
        catch (Exception e) {
            e.printStackTrace();
            System.out.println("Could not read file");
        }

    }
}
