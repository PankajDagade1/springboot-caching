package com.example.main.service.impl;


import java.util.List;


import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.main.dto.EmployeeRequest;
import com.example.main.dto.EmployeeResponse;
import com.example.main.entity.Employee;
import com.example.main.repository.EmployeeRepository;
import com.example.main.service.EmployeeService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {
	
	private final static String CACHE_NAME = "employee";
	
	@Autowired private ModelMapper mapper;
	
	@Autowired private EmployeeRepository employeeRepositry;

	@Override
	@CachePut(cacheNames = CACHE_NAME, key = "#result.id")
	public EmployeeResponse createNewEmployee(EmployeeRequest employeeRequest) {
		log.info("creating new employee with email : {}",employeeRequest.getEmail());
		
		List<Employee> exisitngEmp = employeeRepositry.findByEmail(employeeRequest.getEmail());
		
		if(!exisitngEmp.isEmpty()) {
			log.error("Employee already exists with email : {}", employeeRequest.getEmail());
			
			throw new RuntimeException("Employee already exists with email : "+employeeRequest.getEmail());
		}
		
		Employee employee =  mapper.map(employeeRequest, Employee.class);
		
		Employee savedEmployee =  employeeRepositry.save(employee);
		
		log.info("successfully created new employee with id : {}", savedEmployee.getEmpId());

		return mapper.map(savedEmployee, EmployeeResponse.class);
	}

	@Override
	@Cacheable(cacheNames = CACHE_NAME, key = "#result.id")
	public List<EmployeeResponse> getAllEmployees(Pageable pageable) {
		
		log.info("Fetching list of employees : {} ");
		
		List<Employee> employees = employeeRepositry.findAll(pageable).getContent();

		return employees.stream()
		         .map(emp -> mapper.map(emp, EmployeeResponse.class))
		         .toList();
	}

	@Override
	@Cacheable(cacheNames = CACHE_NAME, key = "#id")
	public EmployeeResponse getEmployeeById(Integer id) {
		
		log.info("Fetching employee with id : {}",id);
		
		Employee employee = employeeRepositry.findById(id)
				.orElseThrow(() -> {
					log.error("Employee not found with id : {}",id);
					 throw new RuntimeException("Employee not found with id : {} "+id);
				});
		
		return mapper.map(employee, EmployeeResponse.class);
		
	}
	

	@Override
	@CachePut(cacheNames = CACHE_NAME, key = "#id")
	public EmployeeResponse updateEmployee(Integer id, EmployeeRequest employeeRequest) {
		
		log.info("Fetch id of emp : {}",id);
		Employee existingEmp = employeeRepositry.findById(id)
				.orElseThrow(() -> {
					log.error("Employee not found with id : ",id);
					throw new RuntimeException("Empployee not with id "+id);
				});;
				
	   existingEmp.setEmpName(employeeRequest.getEmpName());
	   existingEmp.setEmail(employeeRequest.getEmail());
	   existingEmp.setEmpSalary(employeeRequest.getEmpSalary());
	   
	   Employee updatedEmployee  = employeeRepositry.save(existingEmp);
		return mapper.map(updatedEmployee, EmployeeResponse.class);
	}

	@Override
	@CacheEvict(cacheNames = CACHE_NAME, key="#id")
	public EmployeeResponse deleteEmp(Integer id) {
		
		log.info("Fetch Employee of Id : {}",id);
		Employee existingEmp = employeeRepositry.findById(id)
				.orElseThrow(() -> {
					log.error("Employee not found with id : {} ",id);
					throw new RuntimeException("Employee not with Id : {}"+id);
				});
		
		employeeRepositry.delete(existingEmp);
		 
		return mapper.map(existingEmp, EmployeeResponse.class);
	}

}
