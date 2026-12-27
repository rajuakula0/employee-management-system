package com.alpha.department_service.controller;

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

import com.alpha.department_service.entity.Department;
import com.alpha.department_service.service.DepartmentService;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
	
	private final DepartmentService departmentservice;
	
	public DepartmentController(DepartmentService departmentservice) {
		this.departmentservice=departmentservice;
	}
	
	@PostMapping
	public ResponseEntity<Department> addDepartment(@RequestBody Department department){
		return new ResponseEntity<>(departmentservice.addDepartment(department),HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Department>> getAllDepartments(){
		return new ResponseEntity<>(departmentservice.getAllDepartments(),HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Department> getDepartmentById(@PathVariable Long id){
		return new ResponseEntity<Department>(departmentservice.getDepartmentById(id),HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Department> updateDepartment(@PathVariable Long id, @RequestBody Department department){
		return new ResponseEntity<Department>(departmentservice.updateDepartment(id, department),HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteDepartment(@PathVariable Long id){
		departmentservice.deleteDepartment(id);
		return new ResponseEntity<String>("Department Deleted Successfully",HttpStatus.OK);
	}

}
