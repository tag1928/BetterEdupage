package com.education.betteredupage.controller;

import com.education.betteredupage.entity.Assignment;
import com.education.betteredupage.service.AssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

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

	@GetMapping("/classroom/{classroom}")
	public ResponseEntity<List<Assignment>> getByClassroom(@PathVariable String classroom)
	{
		List<Assignment> assignments = assignmentService.getByGrade(classroom);
		return ResponseEntity.ok(assignments);
	}
}
