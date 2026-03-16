package com.education.betteredupage.entity;

import com.education.betteredupage.repository.AssignmentRepository;
import com.education.betteredupage.repository.TeacherRepository;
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

	@Autowired
	private TeacherRepository teacherRepository;

	@Test
	public void test()
	{
		Teacher teacher = new Teacher();
		teacher.setName("John");
		teacher.setSurname("Marston");
		teacher.setTeachesSubject("Life lessons");
		teacher.setPhoneNumber("12345");
		teacher.setEmail("john.marston@test.com");
		teacher.setUsername("johnmarston");
		teacher.setPassword("bestpassword");
		teacher.setActive(true);
		teacherRepository.save(teacher);

		Assignment assignment = new Assignment();
		assignment.setTeacher(teacher);
		assignment.setClassRoom("5A");
		assignment.setSubject("Life advice");
		assignment.setTitle("Lesson 1");
		assignment.setDescription("On page 2 of book, realise books don't teach everything, so go and experience life!");
		assignment.setDeadline(Date.from(Instant.now()));
		assignment.setCreatedAt(Date.from(Instant.now()));

		assignmentRepository.save(assignment);
	}

	@Test
	public void testInvalidAssignment()
	{
		Teacher teacher = new Teacher();
		teacher.setName("John");
		teacher.setSurname("Marston");
		teacher.setTeachesSubject("Life lessons");
		teacher.setPhoneNumber("12345");
		teacher.setEmail("john.marston2@test.com");
		teacher.setUsername("johnmarston2");
		teacher.setPassword("bestpassword");
		teacher.setActive(true);
		teacherRepository.save(teacher);

		Assignment invalidAssignment = new Assignment();
		invalidAssignment.setTeacher(teacher);
		invalidAssignment.setSubject("Life advice");
		invalidAssignment.setDescription("Missing deadline");

		Assertions.assertThrows(IllegalArgumentException.class, () -> assignmentService.add(invalidAssignment));
	}

	@Test
	public void testInvalidAssignmentMissingGrade()
	{
		Teacher teacher = new Teacher();
		teacher.setName("John");
		teacher.setSurname("Marston");
		teacher.setTeachesSubject("Life lessons");
		teacher.setPhoneNumber("12345");
		teacher.setEmail("john.marston3@test.com");
		teacher.setUsername("johnmarston3");
		teacher.setPassword("bestpassword");
		teacher.setActive(true);
		teacherRepository.save(teacher);

		Assignment invalidAssignment = new Assignment();
		invalidAssignment.setTeacher(teacher);
		invalidAssignment.setSubject("Life advice");
		invalidAssignment.setDescription("Missing grade");
		invalidAssignment.setDeadline(Date.from(Instant.now()));

		Assertions.assertThrows(IllegalArgumentException.class, () -> assignmentService.add(invalidAssignment));
	}
}
