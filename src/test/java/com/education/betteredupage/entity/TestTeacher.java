package com.education.betteredupage.entity;

import com.education.betteredupage.dto.TeacherJson;
import com.education.betteredupage.repository.TeacherRepository;
import com.education.betteredupage.service.TeacherService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TestTeacher
{
	@Autowired
	private TeacherRepository teacherRepository;

	@Autowired
	private TeacherService teacherService;

	Teacher teacher = new Teacher();

	@BeforeEach
	void setup()
	{
		teacher.setName("John");
		teacher.setSurname("Marston");
		teacher.setTeachesSubject("Life lessons");
		teacher.setPhoneNumber("12345");
		teacher.setEmail("johnmarston.teacher@gmail.com");
		teacher.setUsername("johnmarston_teacher");
		teacher.setPassword("bsetpassword");
		teacher.setActive(true);
	}

	@Test
	public void testRepository()
	{
		teacherRepository.save(teacher);
	}

	@Test
	public void testService()
	{
		TeacherJson otherTeacher = new TeacherJson(
			null,
			"Jane",
			"Marston",
			"History",
			"54321",
			"jane.marston.teacher@gmail.com",
			"jane_marston_teacher",
			"bestpassword",
			true
		);
		teacherService.add(otherTeacher);
	}
}
