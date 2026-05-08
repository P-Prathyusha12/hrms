package com.hrms.service;

import java.util.List;

import com.hrms.entity.Employee;
import com.hrms.entity.Payroll;

public interface PayrollService {
    Payroll generatePayroll(Employee employee, int presentDays);
    List<Payroll> getAll();
}