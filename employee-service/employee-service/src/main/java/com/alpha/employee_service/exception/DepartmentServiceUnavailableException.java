package com.alpha.employee_service.exception;

public class DepartmentServiceUnavailableException extends RuntimeException{
	public DepartmentServiceUnavailableException(String message) {
		super(message);
	}
}
