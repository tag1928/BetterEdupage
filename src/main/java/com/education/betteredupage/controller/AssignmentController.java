package com.education.betteredupage.controller;

import com.education.betteredupage.entity.Assignment;
import com.education.betteredupage.service.AssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/assignment")
public class AssignmentController
{
	@Autowired
	private AssignmentService assignmentService;

	@PostMapping("/post")
	public ResponseEntity<Assignment> post(@RequestBody Assignment assignment)
	{
		try
		{
			assignmentService.add(assignment);
		}
		catch (IllegalArgumentException e)
		{
			return  ResponseEntity.badRequest().build();
		}

		return ResponseEntity.ok().build();
	}
}