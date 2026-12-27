package com.alpha.employee_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.alpha.employee_service.config.DepartmentErrorDecoder;
import com.alpha.employee_service.dto.DepartmentDto;

@FeignClient(name = "department-client", url="http://localhost:8082", configuration = DepartmentErrorDecoder.class,
    fallback = DepartmentClientFallback.class)
public interface DepartmentClient {
	
	@GetMapping("/departments/{id}")
	DepartmentDto getDepartmentById(@PathVariable Long id);

}
