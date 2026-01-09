package com.example.Testvibin.service;

import com.example.Testvibin.contract.EmployeeRequest;
import com.example.Testvibin.contract.EmployeeResponse;
import com.example.Testvibin.exception.IdNotFound;
import com.example.Testvibin.model.Employeelist;
import com.example.Testvibin.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeResponse saveEmployee(EmployeeRequest employeeRequest) {
        Employeelist employee = new Employeelist();
        employee.setEmpCode(employeeRequest.getEmpCode());
        employee.setName(employeeRequest.getName());
        employee.setEmail(employeeRequest.getEmail());
        employee.setDepartment(employeeRequest.getDepartment());
        employee.setSalary(employeeRequest.getSalary());
        Employeelist savedemployee = employeeRepository.save(employee);

        return getEmployeeResponse(savedemployee);
    }
    private EmployeeResponse getEmployeeResponse(Employeelist savedemployee) {
        EmployeeResponse employeeResponse = new EmployeeResponse();
        employeeResponse.setId(savedemployee.getId());
        employeeResponse.setEmpCode(savedemployee.getEmpCode());
        employeeResponse.setName(savedemployee.getName());
        employeeResponse.setEmail(savedemployee.getEmail());
        employeeResponse.setDepartment(savedemployee.getDepartment());
        employeeResponse.setSalary(savedemployee.getSalary());
        return employeeResponse;
    }

    public List<EmployeeResponse> getAllEmployees() {
        List<Employeelist> employees = employeeRepository.findAll();
        List<EmployeeResponse> employeeResponses = new ArrayList<>();

        for (Employeelist employee : employees) {
            EmployeeResponse employeeResponse = getEmployeeResponse(employee);
            employeeResponses.add(employeeResponse);
        }

        return employeeResponses;
    }

    public EmployeeResponse getByEmpCode(String empCode) {
        Employeelist employee = employeeRepository.findByEmpCode(empCode)
                .orElseThrow(() -> new IdNotFound("Employee not found with empCode: " + empCode));
        EmployeeResponse employeeResponse = getEmployeeResponse(employee);

        return employeeResponse;
    }

    public EmployeeResponse updateEmployee(String empCode, EmployeeRequest employeeRequest) {
        Employeelist existingEmployee = employeeRepository.findByEmpCode(empCode)
                .orElseThrow(() -> new IdNotFound("Employee not found with empCode: " + empCode));
         if(employeeRequest.getName() != null){
             existingEmployee.setName(employeeRequest.getName());
         }
         if(employeeRequest.getEmail() != null){
             existingEmployee.setEmail(employeeRequest.getEmail());
         }
         if(employeeRequest.getDepartment() != null){
                existingEmployee.setDepartment(employeeRequest.getDepartment());
         }
         if(employeeRequest.getSalary() != 0.0){
                existingEmployee.setSalary(employeeRequest.getSalary());
         }

       Employeelist savedemployee = employeeRepository.save(existingEmployee);

        return getEmployeeResponse(savedemployee);
    }

    public void deleteEmployee(String empCode) {
        Employeelist existingEmployee = employeeRepository.findByEmpCode(empCode)
                .orElseThrow(() -> new IdNotFound("Employee not found with empCode: " + empCode));
        employeeRepository.delete(existingEmployee);
    }

}
