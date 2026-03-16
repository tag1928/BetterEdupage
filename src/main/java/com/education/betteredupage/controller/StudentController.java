package com.education.betteredupage.controller;

import com.education.betteredupage.dto.StudentJson;
import com.education.betteredupage.service.AuthenticationService;
import com.education.betteredupage.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.AuthenticationException;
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
	private AuthenticationService authenticationService;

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

	@GetMapping("/search")
	public ResponseEntity<List<StudentJson>> search(
		@RequestParam(required = false) String name,
		@RequestParam(required = false) String surname,
		@RequestParam(required = false) String classRoom
	)
	{
		return ResponseEntity.ok(studentService.search(name, surname, classRoom));
	}

	@PostMapping("/login")
	public ResponseEntity<Map<String, String>> login(@RequestParam String username, @RequestParam String password, HttpServletRequest request)
	{
		try
		{
			authenticationService.login(username, password, request);

			StudentJson student = studentService.getByUsername(username);
			String studentId = student.getID();
			String classRoom = student.getClassRoom();
			return ResponseEntity.ok(Map.of("studentId", studentId, "classRoom", classRoom));
		}
		catch (AuthenticationException | IllegalArgumentException e)
		{
			return ResponseEntity.status(401).build();
		}
	}
}
