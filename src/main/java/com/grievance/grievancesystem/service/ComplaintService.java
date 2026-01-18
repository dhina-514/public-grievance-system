package com.grievance.grievancesystem.service;

import com.grievance.grievancesystem.dto.ComplaintRequest;
import com.grievance.grievancesystem.entity.*;
import com.grievance.grievancesystem.repository.ComplaintRepository;
import com.grievance.grievancesystem.repository.DepartmentRepository;
import com.grievance.grievancesystem.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ComplaintService {

    private final ComplaintRepository complaintRepository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;

    public ComplaintService(
            ComplaintRepository complaintRepository,
            UserRepository userRepository,
            DepartmentRepository departmentRepository
    ) {
        this.complaintRepository = complaintRepository;
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
    }

    // 🔥 CREATE COMPLAINT
    public Complaint createComplaint(ComplaintRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException(
                        "User not found with id: " + request.getUserId()
                ));

        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new RuntimeException(
                        "Department not found with id: " + request.getDepartmentId()
                ));

        Complaint complaint = new Complaint();
        complaint.setComplaintNumber("CMP-" + UUID.randomUUID());
        complaint.setTitle(request.getTitle());
        complaint.setDescription(request.getDescription());
        complaint.setCategory(request.getCategory());
        complaint.setLocationAddress(request.getLocationAddress());
        complaint.setUser(user);
        complaint.setDepartment(department);
        complaint.setStatus(ComplaintStatus.SUBMITTED);
        complaint.setCreatedAt(LocalDateTime.now());

        return complaintRepository.save(complaint);
    }

    // 🔥 GET BY USER
    public List<Complaint> getByUser(Integer userId) {
        return complaintRepository.findByUser_UserId(userId);
    }

    // 🔥 GET BY DEPARTMENT
    public List<Complaint> getByDepartment(Integer deptId) {
        return complaintRepository.findByDepartment_DepartmentId(deptId);
    }

    // 🔥 UPDATE STATUS
    public Complaint updateStatus(Integer id, ComplaintStatus status) {
        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Complaint not found with id: " + id
                ));

        complaint.setStatus(status);
        return complaintRepository.save(complaint);
    }
}
