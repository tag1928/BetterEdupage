package com.education.betteredupage.controller;

import com.education.betteredupage.entity.Teacher;
import com.education.betteredupage.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teacher")
public class TeacherController
{
	@Autowired
	private TeacherService teacherService;

	@PostMapping("/register")
	public ResponseEntity<Void> post(@RequestBody Teacher teacher)
	{
		try
		{
			teacherService.add(teacher);
		}
		catch (IllegalArgumentException e)
		{
			return ResponseEntity.badRequest().build();
		}
		return ResponseEntity.ok().build();
	}
}