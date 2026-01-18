package com.grievance.grievancesystem.repository;

import com.grievance.grievancesystem.entity.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaint, Integer> {

    List<Complaint> findByUser_UserId(Integer userId);

    List<Complaint> findByDepartment_DepartmentId(Integer departmentId);
}
