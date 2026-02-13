package com.education.betteredupage.controller;

import com.education.betteredupage.dto.GradeJson;
import com.education.betteredupage.entity.Grade;
import com.education.betteredupage.service.GradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}