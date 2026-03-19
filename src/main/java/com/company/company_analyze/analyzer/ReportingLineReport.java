package com.company.company_analyze.analyzer;

import com.company.company_analyze.model.Employee;


public class ReportingLineReport {

    private final Employee employee;
    private final int excessLevels;

    public ReportingLineReport(Employee employee, int excessLevels) {
        this.employee = employee;
        this.excessLevels = excessLevels;
    }

    public Employee getEmployee() {
        return employee;
    }

    public int getExcessLevels() {
        return excessLevels;
    }
}
