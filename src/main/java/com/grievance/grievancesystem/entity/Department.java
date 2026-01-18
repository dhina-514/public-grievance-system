package com.grievance.grievancesystem.entity;

import lombok.Data;
import jakarta.persistence.*;

@Data
@Entity
@Table(name = "departments", uniqueConstraints = {
        @UniqueConstraint(columnNames = "name")
})
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer departmentId;

    @Column(nullable = false, unique = true)
    private String name;

    private String description;
    private String contactEmail;
    private String contactPhone;

    // getters & setters
}
