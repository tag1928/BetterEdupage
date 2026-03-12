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
		student.setUsername("cooljack_15");
		student.setPassword("secure_password");
		student.setParentEmail("WW.alsdkfj");
		student.setParentPhoneNumber(1111);

		Grade grade = new Grade();
		grade.setStudent(student);
		grade.setSubject("math");
		grade.setGradeValue(10);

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
		student.setUsername("cooljack_15");
		student.setPassword("secure_password");
		student.setParentEmail("WW.alsdkfj");
		student.setParentPhoneNumber(1111);

		studentRepository.save(student);

		GradeJson gradeJson = new GradeJson(student.getID().toString(), "math", 0);

		Assertions.assertThrows(IllegalArgumentException.class, () -> gradeService.add(gradeJson));
	}
}
