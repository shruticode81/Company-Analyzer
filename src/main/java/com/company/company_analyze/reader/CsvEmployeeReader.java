package com.company.company_analyze.reader;

import com.company.company_analyze.model.Employee;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;


public class CsvEmployeeReader {

    private static final int EXPECTED_COLUMNS = 5;


    public List<Employee> read(String filePath) throws IOException {
        List<Employee> employees = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(Path.of(filePath))) {
            String headerLine = reader.readLine();
            if (headerLine == null) {
                throw new IllegalArgumentException("CSV file is empty — expected a header row");
            }

            int lineNumber = 1;
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) {
                    continue;
                }
                employees.add(parseLine(line, lineNumber));
            }
        }

        return employees;
    }

    private Employee parseLine(String line, int lineNumber) {
        String[] parts = line.split(",", -1);

        if (parts.length != EXPECTED_COLUMNS) {
            throw new IllegalArgumentException(
                    "Line " + lineNumber + ": expected " + EXPECTED_COLUMNS
                            + " columns but found " + parts.length);
        }

        try {
            int id = Integer.parseInt(parts[0].trim());
            String firstName = parts[1].trim();
            String lastName = parts[2].trim();
            int salary = Integer.parseInt(parts[3].trim());
            String managerIdStr = parts[4].trim();
            Integer managerId = managerIdStr.isEmpty() ? null : Integer.parseInt(managerIdStr);

            return new Employee(id, firstName, lastName, salary, managerId);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Line " + lineNumber + ": invalid numeric value — " + e.getMessage());
        }
    }
}
