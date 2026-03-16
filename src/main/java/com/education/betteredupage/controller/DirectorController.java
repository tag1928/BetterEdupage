package com.education.betteredupage.controller;

import com.education.betteredupage.dto.DirectorRegistrationJson;
import com.education.betteredupage.dto.StudentJson;
import com.education.betteredupage.dto.TeacherJson;
import com.education.betteredupage.entity.SchoolDirector;
import com.education.betteredupage.service.AuthenticationService;
import com.education.betteredupage.service.SchoolDirectorService;
import com.education.betteredupage.service.StudentService;
import com.education.betteredupage.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/director")
public class DirectorController
{
	@Autowired
	private SchoolDirectorService schoolDirectorService;

	@Autowired
	private TeacherService teacherService;

	@Autowired
	private StudentService studentService;

	@Autowired
	private AuthenticationService authenticationService;

	@PostMapping("/register")
	public ResponseEntity<Void> register(@RequestBody DirectorRegistrationJson registration)
	{
		try
		{
			schoolDirectorService.register(registration);
			return ResponseEntity.ok().build();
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
			authenticationService.login(username, password, request);

			SchoolDirector director = schoolDirectorService.findByUsername(username);

			return ResponseEntity.ok(
				Map.of(
					"directorId", director.getID().toString(),
					"schoolId", director.getSchool() != null ? director.getSchool().getID().toString() : ""
				)
			);
		}
		catch (AuthenticationException | IllegalArgumentException e)
		{
			return ResponseEntity.status(401).build();
		}
	}

	@PostMapping("/teachers")
	public ResponseEntity<Void> createTeacher(@RequestBody TeacherJson teacher)
	{
		try
		{
			teacherService.add(teacher);
			return ResponseEntity.ok().build();
		}
		catch (IllegalArgumentException e)
		{
			return ResponseEntity.badRequest().build();
		}
	}

	@PostMapping("/students")
	public ResponseEntity<Void> createStudent(@RequestBody StudentJson student)
	{
		try
		{
			studentService.add(student);
			return ResponseEntity.ok().build();
		}
		catch (IllegalArgumentException e)
		{
			return ResponseEntity.badRequest().build();
		}
	}

	@PutMapping("/teachers/{teacherId}")
	public ResponseEntity<Void> updateTeacher(@PathVariable UUID teacherId, @RequestBody TeacherJson update)
	{
		try
		{
			teacherService.update(teacherId, update);
			return ResponseEntity.ok().build();
		}
		catch (IllegalArgumentException e)
		{
			return ResponseEntity.badRequest().build();
		}
	}

	@PutMapping("/students/{studentId}")
	public ResponseEntity<Void> updateStudent(@PathVariable UUID studentId, @RequestBody StudentJson update)
	{
		try
		{
			studentService.update(studentId, update);
			return ResponseEntity.ok().build();
		}
		catch (IllegalArgumentException e)
		{
			return ResponseEntity.badRequest().build();
		}
	}

	@PostMapping("/teachers/{teacherId}/deactivate")
	public ResponseEntity<Void> deactivateTeacher(@PathVariable UUID teacherId)
	{
		try
		{
			teacherService.deactivate(teacherId);
			return ResponseEntity.ok().build();
		}
		catch (IllegalArgumentException e)
		{
			return ResponseEntity.badRequest().build();
		}
	}

	@PostMapping("/students/{studentId}/deactivate")
	public ResponseEntity<Void> deactivateStudent(@PathVariable UUID studentId)
	{
		try
		{
			studentService.deactivate(studentId);
			return ResponseEntity.ok().build();
		}
		catch (IllegalArgumentException e)
		{
			return ResponseEntity.badRequest().build();
		}
	}

	@DeleteMapping("/teachers/{teacherId}")
	public ResponseEntity<Void> deleteTeacher(@PathVariable UUID teacherId)
	{
		try
		{
			teacherService.delete(teacherId);
			return ResponseEntity.ok().build();
		}
		catch (IllegalArgumentException e)
		{
			return ResponseEntity.badRequest().build();
		}
	}

	@DeleteMapping("/students/{studentId}")
	public ResponseEntity<Void> deleteStudent(@PathVariable UUID studentId)
	{
		try
		{
			studentService.delete(studentId);
			return ResponseEntity.ok().build();
		}
		catch (IllegalArgumentException e)
		{
			return ResponseEntity.badRequest().build();
		}
	}

	@GetMapping("/teachers")
	public ResponseEntity<List<TeacherJson>> getTeachers(@RequestParam boolean active)
	{
		return ResponseEntity.ok(teacherService.getByActive(active));
	}

	@GetMapping("/students")
	public ResponseEntity<List<StudentJson>> getStudents(@RequestParam boolean active)
	{
		return ResponseEntity.ok(studentService.getByActive(active));
	}
}
