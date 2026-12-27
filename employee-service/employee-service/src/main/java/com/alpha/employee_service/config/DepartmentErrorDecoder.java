package com.alpha.employee_service.config;

import org.springframework.stereotype.Component;

import com.alpha.employee_service.exception.DepartmentNotFoundException;

import feign.Response;
import feign.codec.ErrorDecoder;

@Component
public class DepartmentErrorDecoder implements ErrorDecoder{
	@Override
	public Exception decode(String methodkey, Response response) {
		
		if(response.status() == 404) {
			return new DepartmentNotFoundException("Department Not Found");
		}
		
		if(response.status() == 500) {
			return new RuntimeException("Department service internal exception");
		}
		
		return new RuntimeException("Department service error "+response.status());
	}

}
