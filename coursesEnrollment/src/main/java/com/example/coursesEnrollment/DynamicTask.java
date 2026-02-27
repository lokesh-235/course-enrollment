package com.example.coursesEnrollment;

import org.springframework.stereotype.Component;

@Component
public class DynamicTask implements Runnable{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("Dynamic task is running");
	}
	
}
