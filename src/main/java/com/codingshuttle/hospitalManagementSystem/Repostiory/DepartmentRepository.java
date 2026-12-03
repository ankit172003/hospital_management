package com.codingshuttle.hospitalManagementSystem.Repostiory;

import com.codingshuttle.hospitalManagementSystem.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}