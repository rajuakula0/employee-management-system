package com.alpha.notification_service.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeEvent {
	
	private Long employeeid;
    private String name;
    private String email;
    private String eventtype;

}
