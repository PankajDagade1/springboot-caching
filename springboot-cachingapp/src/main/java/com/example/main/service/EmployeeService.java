package com.example.main.service;

import java.util.List;

import org.springframework.data.domain.Pageable;

import com.example.main.dto.EmployeeRequest;
import com.example.main.dto.EmployeeResponse;

public interface EmployeeService {

	EmployeeResponse createNewEmployee(EmployeeRequest employeeRequest);

	List<EmployeeResponse> getAllEmployees(Pageable pageable);

	EmployeeResponse getEmployeeById(Integer id);

	EmployeeResponse updateEmployee(Integer id, EmployeeRequest employeeRequest);

	EmployeeResponse deleteEmp(Integer id);

}
