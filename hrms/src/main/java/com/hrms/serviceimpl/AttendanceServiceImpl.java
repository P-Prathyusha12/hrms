package com.hrms.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hrms.entity.Attendance;
import com.hrms.entity.Employee;
import com.hrms.repository.AttendanceRepository;
import com.hrms.repository.EmployeeRepository;
import com.hrms.service.AttendanceService;

import lombok.RequiredArgsConstructor;

	@Service
	@RequiredArgsConstructor
	public class AttendanceServiceImpl implements AttendanceService {
    @Autowired
    private AttendanceRepository repo;
    private EmployeeRepository employeeRepo;

    @Override
    public Attendance markAttendance(Attendance attendance) {

        Long empId = attendance.getEmployee().getId();

        Employee employee = employeeRepo.findById(empId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        attendance.setEmployee(employee);

        return repo.save(attendance);
    }

	@Override
	public List<Attendance> getByEmployee(Long empId) {
		// TODO Auto-generated method stub
		return null;
	}

}