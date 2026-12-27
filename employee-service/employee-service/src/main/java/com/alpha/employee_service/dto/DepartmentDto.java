package com.alpha.employee_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentDto {
	
	private Long id;
	private String departmentname;
	private String departmentcode;
	private String discription;
}
