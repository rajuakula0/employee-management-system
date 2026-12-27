package com.alpha.employee_service.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeUpdatedEvent {
	
	private Long employeeid;
    private String name;
    private String email;

}
