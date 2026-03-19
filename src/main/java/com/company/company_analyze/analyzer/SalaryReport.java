package com.company.company_analyze.analyzer;

import com.company.company_analyze.model.Employee;


public class SalaryReport {

    private final Employee employee;
    private final double amount;

    public SalaryReport(Employee employee, double amount) {
        this.employee = employee;
        this.amount = amount;
    }

    public Employee getEmployee() {
        return employee;
    }

    public double getAmount() {
        return amount;
    }
}
