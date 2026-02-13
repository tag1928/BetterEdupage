package com.education.betteredupage.entity;

import com.education.betteredupage.repository.TeacherRepository;
import com.education.betteredupage.service.TeacherService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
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
		teacher.setEmail("johnmarston@gmail.com");
		teacher.setUsername("johnmarston");
		teacher.setPassword("bsetpassword");
	}

	@Test
	public void testRepository()
	{
		teacherRepository.save(teacher);
	}

	@Test
	public void testService()
	{
		teacherService.add(teacher);
	}

	@Test
	public void testInvalidTeacher()
	{
		Teacher invalidTeacher = new Teacher();
		invalidTeacher.setName("John");
		invalidTeacher.setSurname("Marston");
		invalidTeacher.setTeachesSubject("Life lessons");
		invalidTeacher.setUsername("johnmarston");
		invalidTeacher.setPassword("bsetpassword");

		Assertions.assertThrows(IllegalArgumentException.class, () -> teacherService.add(invalidTeacher));
	}
}
