package com.example.Testvibin.repository;

import com.example.Testvibin.model.Employeelist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface EmployeeRepository extends JpaRepository<Employeelist, UUID> {
    Optional<Employeelist> findByEmpCode(String empCode);
    void deleteByEmpCode(String empCode);
}
