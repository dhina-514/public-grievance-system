package com.grievance.grievancesystem.controller;

import com.grievance.grievancesystem.dto.ComplaintRequest;
import com.grievance.grievancesystem.entity.Complaint;
import com.grievance.grievancesystem.entity.ComplaintStatus;
import com.grievance.grievancesystem.service.ComplaintService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/complaints")
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @PostMapping
    public Complaint create(@RequestBody ComplaintRequest request) {
        return complaintService.createComplaint(request);
    }

    @GetMapping("/user/{userId}")
    public List<Complaint> getByUser(@PathVariable Integer userId) {
        return complaintService.getByUser(userId);
    }

    @GetMapping("/department/{deptId}")
    public List<Complaint> getByDepartment(@PathVariable Integer deptId) {
        return complaintService.getByDepartment(deptId);
    }

    @PutMapping("/{id}/status/{status}")
    public Complaint updateStatus(
            @PathVariable Integer id,
            @PathVariable ComplaintStatus status
    ) {
        return complaintService.updateStatus(id, status);
    }
}
