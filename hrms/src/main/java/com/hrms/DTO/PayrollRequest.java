package com.hrms.DTO;

import com.hrms.entity.Employee;

import lombok.Data;

@Data
public class PayrollRequest {
    private Employee employee;
    private int presentDays;
}