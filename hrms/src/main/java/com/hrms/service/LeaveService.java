package com.hrms.service;

import java.util.List;

import com.hrms.entity.Leave;

public interface LeaveService {
    Leave applyLeave(Leave leave);
    Leave approveLeave(Long id);
    List<Leave> getAll();
}