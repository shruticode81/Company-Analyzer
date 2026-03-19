package com.company.company_analyze;

import com.company.company_analyze.analyzer.OrganizationAnalyzer;
import com.company.company_analyze.analyzer.ReportingLineReport;
import com.company.company_analyze.analyzer.SalaryReport;
import com.company.company_analyze.model.Employee;
import com.company.company_analyze.reader.CsvEmployeeReader;

import java.io.IOException;
import java.util.List;


public class CompanyAnalyzeApplication {

    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Usage: java -jar company-analyze.jar <csv-file-path>");
            System.exit(1);
        }

        String filePath = args[0];

        try {
            List<Employee> employees = new CsvEmployeeReader().read(filePath);
            OrganizationAnalyzer analyzer = new OrganizationAnalyzer(employees);

            printSalaryReport("Managers earning LESS than they should",
                    analyzer.findUnderpaidManagers(), "underpaid");

            printSalaryReport("Managers earning MORE than they should",
                    analyzer.findOverpaidManagers(), "overpaid");

            printReportingLineReport(analyzer.findLongReportingLines());

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            System.exit(1);
        } catch (IllegalArgumentException e) {
            System.err.println("Error parsing data: " + e.getMessage());
            System.exit(1);
        }
    }

    private static void printSalaryReport(String title, List<SalaryReport> reports,
                                           String label) {
        System.out.println("=== " + title + " ===");
        if (reports.isEmpty()) {
            System.out.println("  None — all managers are within the acceptable range.");
        } else {
            for (SalaryReport report : reports) {
                System.out.printf("  %s is %s by %.2f%n",
                        report.getEmployee(), label, report.getAmount());
            }
        }
        System.out.println();
    }

    private static void printReportingLineReport(List<ReportingLineReport> reports) {
        System.out.println("=== Employees with reporting line too long ===");
        if (reports.isEmpty()) {
            System.out.println("  None — all reporting lines are within the allowed depth.");
        } else {
            for (ReportingLineReport report : reports) {
                System.out.printf("  %s has a reporting line too long by %d level(s)%n",
                        report.getEmployee(), report.getExcessLevels());
            }
        }
        System.out.println();
    }
}
