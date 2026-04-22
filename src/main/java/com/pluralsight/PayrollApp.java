package com.pluralsight;

import java.io.*;
import java.util.Scanner;


public class PayrollApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the name of the file employee file to process: ");
        String filename = sc.nextLine();
        System.out.print("Enter the name of the payroll file to create: ");
        String payrollName = sc.nextLine();

        try {
            FileReader fileReader = new FileReader(filename);
            BufferedReader bufReader = new BufferedReader(fileReader);

            FileWriter writer = new FileWriter(payrollName);

            String line = bufReader.readLine();

            while ((line = bufReader.readLine()) != null) {
                String[] parts = line.split("\\|");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                double hoursWorked = Double.parseDouble(parts[2]);
                double payRate = Double.parseDouble(parts[3]);

                Employee worker = new Employee(id, name, hoursWorked, payRate);

                writer.write(String.format("ID: %d | Name: %s | Gross Pay: $%.2f%n",
                        worker.getEmployeeID(),
                        worker.getName(),
                        worker.getGrossPay()));

            }

            bufReader.close();
            writer.close();

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Could not read file");
        }
    }
}


