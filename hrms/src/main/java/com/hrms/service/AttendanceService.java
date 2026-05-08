package com.hrms.service;

import java.util.List;

import com.hrms.entity.Attendance;

public interface AttendanceService {
    Attendance markAttendance(Attendance attendance);
    List<Attendance> getByEmployee(Long empId);
}