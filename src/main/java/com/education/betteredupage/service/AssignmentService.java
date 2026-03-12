package com.education.betteredupage.service;

import com.education.betteredupage.entity.Assignment;
import com.education.betteredupage.repository.AssignmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AssignmentService
{
	@Autowired
	private AssignmentRepository assignmentRepository;

	private boolean isValid(Assignment assignment)
	{
		if (assignment.getClassRoom() == null || assignment.getClassRoom().isEmpty()) return false;
		if (assignment.getSubject() == null || assignment.getSubject().isEmpty()) return false;
		if (assignment.getDescription() == null || assignment.getDescription().isEmpty()) return false;
		if (assignment.getDeadline() == null) return false;

		return true;
	}

	public void add(Assignment assignment) throws IllegalArgumentException
	{
		if (isValid(assignment)) assignmentRepository.save(assignment);
		else throw new IllegalArgumentException("At AssignmentService::add(): A necessary field is empty!");
	}

	public java.util.List<Assignment> getByGrade(String grade)
	{
		return assignmentRepository.findByClassRoomOrderByIdAsc(grade);
	}
}
