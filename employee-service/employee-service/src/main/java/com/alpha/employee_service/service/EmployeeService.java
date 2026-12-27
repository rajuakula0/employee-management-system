package com.alpha.employee_service.service;

import java.util.List;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;

import com.alpha.employee_service.client.DepartmentClient;
import com.alpha.employee_service.dto.DepartmentDto;
import com.alpha.employee_service.dto.EmployeeDto;
import com.alpha.employee_service.entity.Employee;
import com.alpha.employee_service.event.EmployeeCreatedEvent;
import com.alpha.employee_service.event.EmployeeEvent;
import com.alpha.employee_service.exception.EmployeeNotFoundException;
import com.alpha.employee_service.kafka.EmployeeProducer;
import com.alpha.employee_service.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	private final EmployeeRepository employeerepository;
	private final DepartmentClient departmentclient;
	private final EmployeeProducer employeeproducer;

	public EmployeeService(EmployeeRepository employeerepository,DepartmentClient departmentclient,EmployeeProducer employeeproducer) {
		this.employeerepository = employeerepository;
		this.departmentclient= departmentclient;
		this.employeeproducer=employeeproducer;
		
	}
	
	public Employee addEmployee(Employee employee) {
		Employee savedemp = employeerepository.save(employee);
		EmployeeEvent emploeecreatedevent = new EmployeeEvent(
				savedemp.getEmployeeid(),savedemp.getName(),savedemp.getEmail(),"CREATED");
		employeeproducer.sendEmployeeEvent(emploeecreatedevent);
		return savedemp;
		
	}
	
	public List<Employee> getAllEmployees(){
		return employeerepository.findAll();
	}
	
	
	@Cacheable(value = "employees" , key = "#id")
	public Employee getEmployeeById(Long id) {
		return employeerepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee Not Found"));
	}
	
	@CachePut(value = "employees" , key = "#id")
	public Employee updateEmployee(Long id,Employee employee) {
		Employee emp = employeerepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
		
		emp.setDepartmentid(employee.getDepartmentid());
		emp.setDesignation(employee.getDesignation());
		emp.setName(employee.getName());
		emp.setPhoneno(employee.getPhoneno());
		emp.setSalary(employee.getSalary());
		emp.setEmail(employee.getEmail());
		Employee updatedemp = employeerepository.save(emp);
		
		EmployeeEvent event = new EmployeeEvent(updatedemp.getEmployeeid(),updatedemp.getName(),updatedemp.getEmail(),"UPDATED");
		employeeproducer.sendEmployeeEvent(event);
		
		return updatedemp;
	}
	
	@CacheEvict(value = "employees", key="#id")
	public void deleteEmployee(Long id) {
		 Employee emp = employeerepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee Not Found"));		 
		 EmployeeEvent event = new EmployeeEvent(
		            emp.getEmployeeid(),
		            emp.getName(),
		            emp.getEmail(),
		            "DELETED"
		    );

		    employeerepository.delete(emp);

		    employeeproducer.sendEmployeeEvent(event);
	}
	
//	public DepartmentDto getDepartmentByid(Long id) {
//		String url = "http://localhost:8082/departments/{id}";
//		DepartmentDto departmentdto = resttemplate.getForObject(url, DepartmentDto.class,id);
//		return departmentdto;
//	}
	
	public EmployeeDto getEmployeeWithDepartment(Long id) {
		Employee employee = employeerepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee Not Found"));
		DepartmentDto department = departmentclient.getDepartmentById(employee.getDepartmentid());
		
		EmployeeDto employeedto = new EmployeeDto();
		employeedto.setDepartmentid(employee.getDepartmentid());
		employeedto.setDesignation(employee.getDesignation());
		employeedto.setEmail(employee.getEmail());
		employeedto.setEmployeeid(employee.getEmployeeid());
		employeedto.setName(employee.getName());
		employeedto.setPhoneno(employee.getPhoneno());
		employeedto.setSalary(employee.getSalary());
		
		employeedto.setDepartmentdto(department);
		
		return employeedto;
	}
	

}
