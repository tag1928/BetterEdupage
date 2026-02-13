package com.education.betteredupage.service;

import com.education.betteredupage.dto.GradeJson;
import com.education.betteredupage.entity.Grade;
import com.education.betteredupage.repository.GradeRepository;
import com.education.betteredupage.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GradeService
{
	@Autowired
	private GradeRepository gradeRepository;

	@Autowired
	private StudentRepository studentRepository;

	private boolean isValid(Grade grade)
	{
		if (grade.getSubject() == null || grade.getSubject().isEmpty()) return false;
		if (grade.getGradeValue() == 0) return false;
		return true;
	}

	private Grade convert(GradeJson gradeJson)
	{
		Grade output = new Grade();
		output.setStudent(studentRepository.getReferenceById(UUID.fromString(gradeJson.getStudentID())));
		output.setSubject(gradeJson.getSubject());
		output.setGradeValue(gradeJson.getGradeValue());

		return output;
	}

	public void add(GradeJson gradeJson) throws IllegalArgumentException
	{
		Grade grade = convert(gradeJson);

		if (isValid(grade)) gradeRepository.save(grade);
		else throw new IllegalArgumentException("At GradeService::add(): A necessary field is empty!");
	}
}