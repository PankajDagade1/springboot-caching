package com.example.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.main.dto.EmployeeRequest;
import com.example.main.dto.EmployeeResponse;
import com.example.main.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
	
	
	@Autowired private EmployeeService employeeService;
	
	
	@PostMapping
	public ResponseEntity<EmployeeResponse> createNewEmployee(@RequestBody EmployeeRequest employeeRequest) {
		EmployeeResponse savedEmployee = employeeService.createNewEmployee(employeeRequest);
		return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<EmployeeResponse>> getAllEmployees(
			@RequestParam(required = false, defaultValue = "1") Integer pageNo,
			@RequestParam(required = false, defaultValue = "4") Integer pageSize
			) {
		List<EmployeeResponse> employees = employeeService.getAllEmployees(PageRequest.of(pageNo-1, pageSize));
		return new ResponseEntity<>(employees, HttpStatus.OK);
	}
	
	@GetMapping("/{empId}")
	public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable("empId") Integer id) {
		EmployeeResponse employee = employeeService.getEmployeeById(id);
		return new ResponseEntity<EmployeeResponse>(employee, HttpStatus.OK);
	}
	
	@PutMapping("/{empId}")
	public ResponseEntity<EmployeeResponse> updateEmployee(
			@PathVariable("empId") Integer id,
			@RequestBody EmployeeRequest employeeRequest
			) {
		EmployeeResponse employee = employeeService.updateEmployee(id, employeeRequest);
		return new ResponseEntity<EmployeeResponse>(employee, HttpStatus.OK);
	}
	
	@DeleteMapping("/{empId}")
	public ResponseEntity<EmployeeResponse> deleteEmployee(@PathVariable("empId") Integer id) {
		EmployeeResponse employee = employeeService.deleteEmp(id);
		return new ResponseEntity<EmployeeResponse>(employee, HttpStatus.OK);
	}
	
	

}
