package com.education.betteredupage.service;

import com.education.betteredupage.dto.GradeJson;
import com.education.betteredupage.entity.Assignment;
import com.education.betteredupage.entity.Grade;
import com.education.betteredupage.repository.AssignmentRepository;
import com.education.betteredupage.repository.GradeRepository;
import com.education.betteredupage.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class GradeService
{
	@Autowired
	private GradeRepository gradeRepository;

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private AssignmentRepository assignmentRepository;

	private boolean isValid(Grade grade)
	{
		if (grade.getStudent() == null) return false;
		if (grade.getSubject() == null || grade.getSubject().isEmpty()) return false;
		if (grade.getGradeValue() == null || grade.getGradeValue() == 0) return false;
		return true;
	}

	private Grade convert(GradeJson gradeJson)
	{
		Grade output = new Grade();
		output.setStudent(studentRepository.getReferenceById(UUID.fromString(gradeJson.getStudentID())));
		output.setSubject(gradeJson.getSubject());
		output.setGradeValue(gradeJson.getGradeValue());
		output.setCreatedAt(Date.from(Instant.now()));
		if (gradeJson.getAssignmentID() != null && !gradeJson.getAssignmentID().isEmpty())
		{
			Assignment assignment = assignmentRepository.getReferenceById(UUID.fromString(gradeJson.getAssignmentID()));
			output.setAssignment(assignment);
		}

		return output;
	}

	private GradeJson convert(Grade grade)
	{
		return new GradeJson(
			grade.getStudent().getID().toString(),
			grade.getSubject(),
			grade.getGradeValue(),
			grade.getAssignment() != null ? grade.getAssignment().getID().toString() : null,
			grade.getCreatedAt() != null ? grade.getCreatedAt().toInstant().toString() : null
		);
	}

	public void add(GradeJson gradeJson) throws IllegalArgumentException
	{
		Grade grade = convert(gradeJson);

		if (isValid(grade)) gradeRepository.save(grade);
		else throw new IllegalArgumentException("At GradeService::add(): A necessary field is empty!");
	}

	public List<GradeJson> getByStudentId(UUID studentId)
	{
		return gradeRepository.findByStudentIdOrderByCreatedAtAsc(studentId)
			.stream()
			.map(this::convert)
			.toList();
	}
}
