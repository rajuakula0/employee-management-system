package com.alpha.employee_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.alpha.employee_service.entity.Employee;
import com.alpha.employee_service.responsestructure.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseStructure<String> employeenotfoundException(EmployeeNotFoundException ex){
		ResponseStructure rs = new ResponseStructure();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMessage(ex.getMessage());
		rs.setData(null);
		return rs;
	}
	
	  @ExceptionHandler(DepartmentNotFoundException.class)
	    public ResponseEntity<String> handleDepartmentNotFound(
	            DepartmentNotFoundException ex) {

	        return ResponseEntity
	                .status(HttpStatus.NOT_FOUND)
	                .body(ex.getMessage());
	    }
	  
	  @ExceptionHandler(DepartmentServiceUnavailableException.class)
	  public ResponseEntity<String> handleDepartmentServiceUnavailable(
	          DepartmentServiceUnavailableException ex) {

	      return ResponseEntity
	              .status(HttpStatus.SERVICE_UNAVAILABLE)
	              .body(ex.getMessage());
	  }

}
