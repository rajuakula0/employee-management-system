package com.alpha.employee_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.employee_service.dto.EmployeeDto;
import com.alpha.employee_service.entity.Employee;
import com.alpha.employee_service.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
	
	private final EmployeeService employeeservice;
	
	public EmployeeController(EmployeeService employeeservice) {
		this.employeeservice=employeeservice;
	}
	
	@PostMapping
	public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee) {
		return new ResponseEntity<>(employeeservice.addEmployee(employee),HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Employee>> getAllEmployees(){
		return new ResponseEntity<List<Employee>>( employeeservice.getAllEmployees(),HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployee(@PathVariable Long id){
		return new ResponseEntity<Employee>(employeeservice.getEmployeeById(id),HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee emp){
		return new ResponseEntity<Employee>(employeeservice.updateEmployee(id, emp),HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable Long id){
		employeeservice.deleteEmployee(id);
		return new ResponseEntity<String>("Employee deleted successfully",HttpStatus.OK);
	}
	
	@GetMapping("/with-department/{id}")
	public ResponseEntity<EmployeeDto> getEmployeeWithDepartment(@PathVariable Long id){
		return new ResponseEntity<EmployeeDto>(employeeservice.getEmployeeWithDepartment(id),HttpStatus.OK);
	}
	
	
}
