package com.education.betteredupage.controller;

import com.education.betteredupage.entity.Student;
import com.education.betteredupage.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController
{
	@Autowired
	private StudentService studentService;

	@PostMapping("/register")
	public ResponseEntity<Void> post(@RequestBody Student student)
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
	public ResponseEntity<List<Student>> getAllStudents()
	{
		List<Student> query = studentService.getAll();

		return ResponseEntity.ok(query);
	}
}