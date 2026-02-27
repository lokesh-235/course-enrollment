package com.example.coursesEnrollment;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ScheduledTask {
	@Scheduled(fixedRate = 5000)
	public void Task() {
		System.out.println("Static task is running");
	}
}
