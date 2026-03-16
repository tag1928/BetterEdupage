package com.education.betteredupage.controller;

import com.education.betteredupage.dto.AssignmentJson;
import com.education.betteredupage.dto.TeacherJson;
import com.education.betteredupage.service.AssignmentService;
import com.education.betteredupage.service.AuthenticationService;
import com.education.betteredupage.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/teacher")
public class TeacherController
{
	@Autowired
	private TeacherService teacherService;

	@Autowired
	private AuthenticationService authenticationService;

	@PostMapping("/register")
	public ResponseEntity<Void> post(@RequestBody TeacherJson teacher)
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

	@PostMapping("/login")
	public ResponseEntity<Map<String, String>> login(@RequestParam String username, @RequestParam String password, HttpServletRequest request)
	{
		try
		{
			authenticationService.login(username, password, request);
			TeacherJson teacher = teacherService.getByUsername(username);
			return ResponseEntity.ok(Map.of("teacherId", teacher.getID()));
		}
		catch (AuthenticationException | IllegalArgumentException e)
		{
			return ResponseEntity.status(401).build();
		}
	}

	@GetMapping("/classes")
	public ResponseEntity<List<String>> getClasses(@RequestParam UUID teacherId)
	{
		try
		{
			TeacherJson teacher = teacherService.getByID(teacherId);
			return ResponseEntity.ok(teacher.getClassRooms());
		}
		catch (IllegalArgumentException e)
		{
			return ResponseEntity.badRequest().build();
		}
	}
}
