package com.education.betteredupage.entity;

import com.education.betteredupage.dto.StudentJson;
import com.education.betteredupage.repository.StudentRepository;
import com.education.betteredupage.service.StudentService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TestStudent
{
	@Autowired
	StudentRepository studentRepository;

	@Autowired
	StudentService studentService;

	Student student;

	@BeforeEach
	void setup()
	{
		student = new Student();
		student.setName("Jack");
		student.setSurname("Smith");
		student.setClassRoom("5A");
		student.setUsername("cooljack_15");
		student.setPassword("secure_password");
		student.setEmail("jack.smith@test.com");
		student.setPhoneNumber("12345");
		student.setParentEmail("WW.braxtonhenley@gmail.com");
		student.setParentPhoneNumber("1111");
		student.setActive(true);
	}
	@Test
	public void test()
	{
		studentRepository.save(student);
	}

	@Test
	public void testInvalidStudent()
	{
		StudentJson invalidStudent = new StudentJson(
			null,
			null,
			null,
			"Smith",
			"5A",
			"cooljack_15",
			"secure_password",
			"student@test.com",
			"12345",
			"WW.braxtonhenley@gmail.com",
			"1111"
		);

		Assertions.assertThrows(IllegalArgumentException.class, () -> studentService.add(invalidStudent));
	}
}
