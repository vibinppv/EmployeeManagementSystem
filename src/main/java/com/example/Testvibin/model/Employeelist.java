package com.example.Testvibin.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.UUID;

@Setter
@Getter
@NoArgsConstructor
@Entity(name = "employeelist")
public class Employeelist {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    private UUID id;

    @Column(name = "emp_code", length = 50, unique = true)
    private String empCode;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "email", length = 255, nullable = false, unique = true)
    private String email;

    @Column(name = "department", length = 100)
    private String department;

    @Column(name = "salary")
    private Double salary;
    }
