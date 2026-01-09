package com.example.Testvibin.controller;

import com.example.Testvibin.contract.EmployeeRequest;
import com.example.Testvibin.contract.EmployeeResponse;
import com.example.Testvibin.contract.Response;
import com.example.Testvibin.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "employee", produces = "application/json")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;
    @SneakyThrows
    @PostMapping
    public ResponseEntity<Response<EmployeeResponse>> createEmployee(@RequestBody EmployeeRequest employeeRequest) {
        return new ResponseEntity<>(
                Response.<EmployeeResponse>builder()
                        .payload(employeeService.saveEmployee(employeeRequest))
                        .message("success")
                                .build(),
                HttpStatus.OK);
    }

    @SneakyThrows
    @GetMapping
    public ResponseEntity<Response<List<EmployeeResponse>>> getAllEmployees() {
        return new ResponseEntity<>(
                Response.<List<EmployeeResponse>>builder()
                        .payload(employeeService.getAllEmployees())
                        .message("success")
                        .build(),
                HttpStatus.OK);
    }

    @SneakyThrows
    @GetMapping(value = "/{empCode}")
    public ResponseEntity<Response<EmployeeResponse>> getByEmpCode(@PathVariable String empCode) {
        return new ResponseEntity<>(
                Response.<EmployeeResponse>builder()
                        .payload(employeeService.getByEmpCode(empCode))
                        .message("success")
                        .build(),
                HttpStatus.OK);
    }

    @SneakyThrows
    @PutMapping(value = "/{empCode}")
    public ResponseEntity<Response<EmployeeResponse>> updateEmployee(@PathVariable String empCode, @RequestBody EmployeeRequest employeeRequest) {
        return new ResponseEntity<>(
                Response.<EmployeeResponse>builder()
                        .payload(employeeService.updateEmployee(empCode, employeeRequest))
                        .message("success")
                        .build(),
                HttpStatus.OK);
    }

    @SneakyThrows
    @DeleteMapping(value = "/{empCode}")
    public String deleteEmployee(@PathVariable String empCode) {
        employeeService.deleteEmployee(empCode);
        return "Employee deleted successfully";
    }
}
