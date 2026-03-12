package com.education.betteredupage.controller;

import com.education.betteredupage.dto.GradeJson;
import com.education.betteredupage.service.GradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/grade")
public class GradeController
{
	@Autowired
	private GradeService gradeService;

	@PostMapping("/post")
	public ResponseEntity<Void> post(@RequestBody GradeJson gradeJson)
	{
		try
		{
			gradeService.add(gradeJson);
		}
		catch (IllegalArgumentException e)
		{
			return ResponseEntity.badRequest().build();
		}

		return ResponseEntity.ok().build();
	}

	@GetMapping("/student/{studentId}")
	public ResponseEntity<List<GradeJson>> getByStudentId(@PathVariable UUID studentId)
	{
		List<GradeJson> grades = gradeService.getByStudentId(studentId);
		return ResponseEntity.ok(grades);
	}
}
