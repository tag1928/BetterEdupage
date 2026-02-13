package com.education.betteredupage.entity;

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
		student.setGrade("5A");
		student.setUsername("cooljack_15");
		student.setPassword("secure_password");
		student.setParentEmail("WW.braxtonhenley@gmail.com");
		student.setParentPhoneNumber(1111);
	}
	@Test
	public void test()
	{
		studentRepository.save(student);
	}

	@Test
	public void testInvalidStudent()
	{
		Student invalidStudent = new Student();
		invalidStudent.setSurname("Smith");
		invalidStudent.setGrade("5A");
		invalidStudent.setUsername("cooljack_15");
		invalidStudent.setPassword("secure_password");
		invalidStudent.setParentEmail("WW.braxtonhenley@gmail.com");
		invalidStudent.setParentPhoneNumber(1111);

		Assertions.assertThrows(IllegalArgumentException.class, () -> studentService.add(invalidStudent));
	}
}
