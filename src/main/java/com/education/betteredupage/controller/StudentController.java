package com.education.betteredupage.controller;

import com.education.betteredupage.dto.StudentJson;
import com.education.betteredupage.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/student")
public class StudentController
{
	@Autowired
	private StudentService studentService;

	@Autowired
	private AuthenticationManager authenticationManager;

	@PostMapping("/register")
	public ResponseEntity<Void> post(@RequestBody StudentJson student)
	{
		try
		{
			studentService.add(student);
		}
		catch(IllegalArgumentException e)
		{
			return ResponseEntity.badRequest().build();
		}
		return ResponseEntity.ok().build();
	}

	@GetMapping("/get")
	public ResponseEntity<List<StudentJson>> getAllStudents()
	{
		List<StudentJson> query = studentService.getAll();

		return ResponseEntity.ok(query);
	}

	@GetMapping("/classroom/{classRoom}")
	public ResponseEntity<List<StudentJson>> getByClassRoom(@PathVariable String classRoom)
	{
		try
		{
			List<StudentJson> query = studentService.getByClassRoom(classRoom);
			return ResponseEntity.ok(query);
		}
		catch (IllegalArgumentException e)
		{
			return ResponseEntity.badRequest().build();
		}
	}

	@PostMapping("/login")
	public ResponseEntity<Map<String, String>> login(@RequestParam String username, @RequestParam String password, HttpServletRequest request)
	{
		try
		{
			Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(username, password)
			);
			SecurityContext context = SecurityContextHolder.createEmptyContext();
			context.setAuthentication(authentication);
			request.getSession(true).setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, context);

			var student = studentService.getByUsername(username);
			String studentId = student.getID().toString();
			String classRoom = student.getClassRoom();
			return ResponseEntity.ok(Map.of("studentId", studentId, "classRoom", classRoom));
		}
		catch (AuthenticationException e)
		{
			return ResponseEntity.status(401).build();
		}
	}
}
