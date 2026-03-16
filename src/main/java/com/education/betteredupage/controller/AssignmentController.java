package com.education.betteredupage.controller;

import com.education.betteredupage.dto.AssignmentJson;
import com.education.betteredupage.service.AssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/assignment")
public class AssignmentController
{
	@Autowired
	private AssignmentService assignmentService;

	@PostMapping("/post")
	public ResponseEntity<Void> post(@RequestBody AssignmentJson assignmentJson)
	{
		try
		{
			assignmentService.add(assignmentJson);
			return ResponseEntity.ok().build();
		}
		catch (IllegalArgumentException e)
		{
			return ResponseEntity.badRequest().build();
		}
	}

	@GetMapping("/classroom/{classroom}")
	public ResponseEntity<List<AssignmentJson>> getByClassroom(@PathVariable String classroom)
	{
		List<AssignmentJson> assignments = assignmentService.getByGrade(classroom);
		return ResponseEntity.ok(assignments);
	}

	@GetMapping("/teacher/{teacherId}")
	public ResponseEntity<List<AssignmentJson>> getByTeacher(@PathVariable UUID teacherId)
	{
		List<AssignmentJson> assignments = assignmentService.getByTeacher(teacherId);
		return ResponseEntity.ok(assignments);
	}

	@PutMapping("/{assignmentId}")
	public ResponseEntity<Void> update(@PathVariable UUID assignmentId, @RequestBody AssignmentJson update)
	{
		try
		{
			assignmentService.update(assignmentId, update);
			return ResponseEntity.ok().build();
		}
		catch (IllegalArgumentException e)
		{
			return ResponseEntity.badRequest().build();
		}
	}

	@DeleteMapping("/{assignmentId}")
	public ResponseEntity<Void> delete(@PathVariable UUID assignmentId)
	{
		try
		{
			assignmentService.delete(assignmentId);
			return ResponseEntity.ok().build();
		}
		catch (IllegalArgumentException e)
		{
			return ResponseEntity.badRequest().build();
		}
	}
}
