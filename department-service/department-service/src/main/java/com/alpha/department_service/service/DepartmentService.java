package com.alpha.department_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.alpha.department_service.entity.Department;
import com.alpha.department_service.exception.DepartmentNotFoundException;
import com.alpha.department_service.repository.DepartmentRepository;

@Service
public class DepartmentService {
	
	private final DepartmentRepository departmentrepository;
	
	public DepartmentService(DepartmentRepository departmentrepository) {
		this.departmentrepository = departmentrepository;
	}
	
	public Department addDepartment(Department department) {
		return departmentrepository.save(department);
	}
	
	public List<Department> getAllDepartments(){
		return departmentrepository.findAll();
	}
	
	public Department getDepartmentById(Long id) {
		return departmentrepository.findById(id).orElseThrow(() -> new DepartmentNotFoundException("Department Not Found"));
	}
	
	public Department updateDepartment(Long id,Department department) {
		Department updateddep = departmentrepository.findById(id).orElseThrow(() -> new DepartmentNotFoundException("Department Not Found"));
		updateddep.setDepartmentcode(department.getDepartmentcode());
		updateddep.setDepartmentname(department.getDepartmentname());
		updateddep.setDiscription(department.getDiscription());
		return departmentrepository.save(updateddep);
	}
	
	public void deleteDepartment(Long id) {
		Department department =departmentrepository.findById(id).orElseThrow(() -> new DepartmentNotFoundException("Department Not Found"));
		departmentrepository.delete(department);
	}

}
