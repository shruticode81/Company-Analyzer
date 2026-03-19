package com.company.company_analyze.analyzer;

import com.company.company_analyze.model.Employee;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class OrganizationAnalyzer {

    private static final double MIN_SALARY_FACTOR = 1.20;
    private static final double MAX_SALARY_FACTOR = 1.50;
    private static final int MAX_REPORTING_DEPTH = 4;

    private final Map<Integer, Employee> employeeById;
    private final Map<Integer, List<Employee>> subordinatesByManagerId;


    public OrganizationAnalyzer(List<Employee> employees) {
        this.employeeById = new HashMap<>();
        this.subordinatesByManagerId = new HashMap<>();

        for (Employee emp : employees) {
            employeeById.put(emp.getId(), emp);
        }

        for (Employee emp : employees) {
            if (emp.getManagerId() != null) {
                subordinatesByManagerId
                        .computeIfAbsent(emp.getManagerId(), k -> new ArrayList<>())
                        .add(emp);
            }
        }
    }


    public List<SalaryReport> findUnderpaidManagers() {
        List<SalaryReport> results = new ArrayList<>();

        for (Map.Entry<Integer, List<Employee>> entry : subordinatesByManagerId.entrySet()) {
            Employee manager = employeeById.get(entry.getKey());
            if (manager == null) {
                continue;
            }

            double avgSubordinateSalary = averageSalary(entry.getValue());
            double minimumExpected = avgSubordinateSalary * MIN_SALARY_FACTOR;

            if (manager.getSalary() < minimumExpected) {
                double shortfall = minimumExpected - manager.getSalary();
                results.add(new SalaryReport(manager, shortfall));
            }
        }

        return results;
    }


    public List<SalaryReport> findOverpaidManagers() {
        List<SalaryReport> results = new ArrayList<>();

        for (Map.Entry<Integer, List<Employee>> entry : subordinatesByManagerId.entrySet()) {
            Employee manager = employeeById.get(entry.getKey());
            if (manager == null) {
                continue;
            }

            double avgSubordinateSalary = averageSalary(entry.getValue());
            double maximumAllowed = avgSubordinateSalary * MAX_SALARY_FACTOR;

            if (manager.getSalary() > maximumAllowed) {
                double excess = manager.getSalary() - maximumAllowed;
                results.add(new SalaryReport(manager, excess));
            }
        }

        return results;
    }


    public List<ReportingLineReport> findLongReportingLines() {
        List<ReportingLineReport> results = new ArrayList<>();

        for (Employee employee : employeeById.values()) {
            int depth = computeDepth(employee);
            if (depth > MAX_REPORTING_DEPTH) {
                results.add(new ReportingLineReport(employee, depth - MAX_REPORTING_DEPTH));
            }
        }

        return results;
    }


    private int computeDepth(Employee employee) {
        int depth = 0;
        Integer currentManagerId = employee.getManagerId();

        while (currentManagerId != null) {
            depth++;
            Employee manager = employeeById.get(currentManagerId);
            if (manager == null) {
                break;
            }
            currentManagerId = manager.getManagerId();
        }

        return depth;
    }

    private double averageSalary(List<Employee> employees) {
        return employees.stream()
                .mapToInt(Employee::getSalary)
                .average()
                .orElse(0.0);
    }
}
