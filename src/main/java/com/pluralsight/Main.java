package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        String filePath = "employeesData.csv"; // make sure the file is in your run working directory


        // try-with-resources automatically closes the reader
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line = br.readLine(); // read the first line (likely the header)
            if (line == null) {
                System.out.println("File is empty.");
                return;
            }

            // If first line looks like header (contains "id" or "name"), skip it.
            if (line.toLowerCase().startsWith("id|") || line.toLowerCase().contains("hours-worked")) {
                // header consumed, continue with next lines
            } else {
                // first line was actual data, process it
                processLine(line);
            }

            // process the rest of the lines
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue; // skip blank lines
                }
                processLine(line);
            }

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

    // Helper method: parse a data line, create Employee, print payroll info
    private static void processLine(String line) {
        // Split on pipe (escape it because split uses regex)
        String[] tokens = line.split("\\|");

        // Basic validation
        if (tokens.length < 4) {
            System.out.println("Skipping malformed line: " + line);
            return;
        }

        // Trim fields to remove leading/trailing spaces
        String id = tokens[0].trim();
        String name = tokens[1].trim();
        String hoursStr = tokens[2].trim();
        String payRateStr = tokens[3].trim();

        // Parse numbers (assuming file is well-formed)
        double hoursWorked = Double.parseDouble(hoursStr);
        double payRate = Double.parseDouble(payRateStr);

        // Create Employee and print
        Employee emp = new Employee(id, name, hoursWorked, payRate);
        System.out.printf("ID: %s | Name: %s | Hours: %.2f | Rate: $%.2f | Gross Pay: $%.2f%n",
                emp.getEmployeeId(),
                emp.getName(),
                emp.getHoursWorked(),
                emp.getPayRate(),
                emp.getGrossPay());
    }
}
