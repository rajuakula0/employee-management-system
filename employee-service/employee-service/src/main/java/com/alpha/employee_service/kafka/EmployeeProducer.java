package com.alpha.employee_service.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.alpha.employee_service.event.EmployeeCreatedEvent;
import com.alpha.employee_service.event.EmployeeEvent;
import com.alpha.employee_service.event.EmployeeUpdatedEvent;

@Service
public class EmployeeProducer {
	
	private final KafkaTemplate<String, Object> kafkatemplate;
	
	   public EmployeeProducer(
	            KafkaTemplate<String, Object> kafkatemplate) {
	        this.kafkatemplate = kafkatemplate;
	    }
	   
	   public void sendEmployeeEvent(EmployeeEvent event) {
		   
		   kafkatemplate.send("employee-events",event);
		   
		   System.out.println(event.getEventtype()+" event sent to kafka!!");
	   }
	   
	

}
