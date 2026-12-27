package com.alpha.notification_service.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.alpha.notification_service.event.EmployeeCreatedEvent;
import com.alpha.notification_service.event.EmployeeEvent;

@Service
public class EmployeeConsumer {

	
	@KafkaListener(
			topics="employee-events",
			groupId="notification-group")
	
	public void consumeEmployeeEvent(EmployeeEvent event) {
		if (event.getEventtype().equals("CREATED")) {

            System.out.println("New Employee Created!");

        } else if (event.getEventtype().equals("UPDATED")) {

            System.out.println("Employee Details Updated!");

        } else if (event.getEventtype().equals("DELETED")) {

            System.out.println("Employee Deleted!");

        }

        System.out.println("Employee ID: " + event.getEmployeeid());
        System.out.println("Employee Name: " + event.getName());
        System.out.println("Employee Email: " + event.getEmail());
        System.out.println("--------------------------------");
	}
}
