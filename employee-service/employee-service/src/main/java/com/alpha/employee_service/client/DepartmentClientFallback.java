package com.alpha.employee_service.client;

import org.springframework.stereotype.Component;

import com.alpha.employee_service.dto.DepartmentDto;
import com.alpha.employee_service.exception.DepartmentServiceUnavailableException;

@Component
public class DepartmentClientFallback implements DepartmentClient{
	
	@Override
	public DepartmentDto getDepartmentById(Long id) {
		throw new DepartmentServiceUnavailableException("Departmentservice is temporarily unavailable");
	}
	
}
