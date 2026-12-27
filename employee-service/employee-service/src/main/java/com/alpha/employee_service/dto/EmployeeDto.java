package com.alpha.employee_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDto {
	
	private Long employeeid;
	private String name;
	private String email;
	private String phoneno;
	private Double salary;
	private String designation;
	private Long departmentid;
	
	private DepartmentDto departmentdto;
}
