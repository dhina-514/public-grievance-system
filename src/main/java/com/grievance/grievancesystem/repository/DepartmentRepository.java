package com.grievance.grievancesystem.repository;

import com.grievance.grievancesystem.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;


public interface DepartmentRepository extends JpaRepository<Department, Integer> {
    boolean existsByName(String name);
}
