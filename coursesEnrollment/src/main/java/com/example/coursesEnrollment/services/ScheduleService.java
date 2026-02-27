package com.example.coursesEnrollment.services;

import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;

import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.stereotype.Service;

import com.example.coursesEnrollment.DynamicTask;

@Service
public class ScheduleService {
	
	private ThreadPoolTaskScheduler scheduler;
	private ScheduledFuture<?> future;
	
	public ScheduleService(ThreadPoolTaskScheduler scheduler) {
		this.scheduler = scheduler;
		
	}
	
	public void stopTask() {
		if(future!=null && future.isCancelled())
			future.cancel(true);
	}
	
	public void startTask(DynamicTask task,Long interval) {
		System.out.println("Task is starts running");
		stopTask();
		future = scheduler.scheduleAtFixedRate(task, interval);
		
	}
}
