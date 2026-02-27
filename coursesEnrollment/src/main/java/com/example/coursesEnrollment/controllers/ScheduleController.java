package com.example.coursesEnrollment.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.coursesEnrollment.DynamicTask;
import com.example.coursesEnrollment.services.ScheduleService;

@RestController
@RequestMapping("/api/scheduler")
public class ScheduleController {
	private DynamicTask task;
	private ScheduleService scheduleService;
	
	public ScheduleController(DynamicTask task , ScheduleService scheduleService) {
		this.task = task;
		this.scheduleService = scheduleService;
	}
	
	@GetMapping
	public String scheduleTask(@RequestParam Long interval) {
		scheduleService.startTask(task,interval);
		return "Task is running successfully ";
	}
}
