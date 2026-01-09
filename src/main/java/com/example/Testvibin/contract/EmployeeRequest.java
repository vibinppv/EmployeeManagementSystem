package com.example.Testvibin.contract;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRequest {
    private String empCode;
    private String name;
    private String email;
    private String department;
    private Double salary;

}
