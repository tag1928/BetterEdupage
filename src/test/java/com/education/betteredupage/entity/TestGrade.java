package com.education.betteredupage.entity;

import com.education.betteredupage.dto.GradeJson;
import com.education.betteredupage.repository.GradeRepository;
import com.education.betteredupage.repository.StudentRepository;
import com.education.betteredupage.service.GradeService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TestGrade
{
	@Autowired
	private GradeRepository gradeRepository;

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private GradeService gradeService;

	@Test
	public void test()
	{
		Student student = new Student();
		student.setName("Jack");
		student.setSurname("Smith");
		student.setClassRoom("5");
		student.setUsername("cooljack_grade");
		student.setPassword("secure_password");
		student.setEmail("jack.smith.grade@test.com");
		student.setPhoneNumber("12345");
		student.setParentEmail("WW.alsdkfj");
		student.setParentPhoneNumber("1111");
		student.setActive(true);

		Grade grade = new Grade();
		grade.setStudent(student);
		grade.setSubject("math");
		grade.setGradeValue(10);
		grade.setCreatedAt(new java.util.Date());

		studentRepository.save(student);
		gradeRepository.save(grade);
	}

	@Test
	public void testInvalidGrade()
	{
		Student student = new Student();
		student.setName("Jack");
		student.setSurname("Smith");
		student.setClassRoom("5");
		student.setUsername("cooljack_grade2");
		student.setPassword("secure_password");
		student.setEmail("jack.smith.grade2@test.com");
		student.setPhoneNumber("12345");
		student.setParentEmail("WW.alsdkfj");
		student.setParentPhoneNumber("1111");
		student.setActive(true);

		studentRepository.save(student);

		GradeJson gradeJson = new GradeJson(student.getID().toString(), "math", 0, null, null);

		Assertions.assertThrows(IllegalArgumentException.class, () -> gradeService.add(gradeJson));
	}
}
