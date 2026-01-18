package com.grievance.grievancesystem.repository;

import com.grievance.grievancesystem.entity.User;
import com.grievance.grievancesystem.entity.UserType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByEmail(String email);

    List<User> findByUserType(UserType userType);

    List<User> findByDepartment_DepartmentId(Integer departmentId);
}
