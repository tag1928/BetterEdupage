package com.education.betteredupage.entity;

import com.education.betteredupage.repository.AssignmentRepository;
import com.education.betteredupage.service.AssignmentService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Instant;
import java.util.Date;

@SpringBootTest
public class TestAssignment
{
	@Autowired
	private AssignmentRepository assignmentRepository;

	@Autowired
	private AssignmentService assignmentService;

	@Test
	public void test()
	{
		Assignment assignment = new Assignment();
		assignment.setSubject("Life advice");
		assignment.setDescription("On page 2 of book, realise books don't teach everything, so go and experience life!");
		assignment.setDeadline(Date.from(Instant.now()));

		assignmentRepository.save(assignment);
	}

	@Test
	public void testInvalidAssignment()
	{
		Assignment invalidAssignment = new Assignment();
		invalidAssignment.setSubject("Life advice");
		invalidAssignment.setDescription("Missing deadline");

		Assertions.assertThrows(IllegalArgumentException.class, () -> assignmentService.add(invalidAssignment));
	}
}
