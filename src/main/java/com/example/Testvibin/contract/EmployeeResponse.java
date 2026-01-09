package com.example.Testvibin.contract;

import lombok.*;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponse {
    private UUID id;
    private String empCode;
    private String name;
    private String email;
    private String department;
    private Double salary;
  }
