package com.education.betteredupage.service;

import com.education.betteredupage.dto.AssignmentJson;
import com.education.betteredupage.entity.Assignment;
import com.education.betteredupage.entity.Teacher;
import com.education.betteredupage.repository.AssignmentRepository;
import com.education.betteredupage.repository.ClassRoomRepository;
import com.education.betteredupage.repository.GradeRepository;
import com.education.betteredupage.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class AssignmentService
{
	@Autowired
	private AssignmentRepository assignmentRepository;

	@Autowired
	private TeacherRepository teacherRepository;

	@Autowired
	private GradeRepository gradeRepository;

	@Autowired
	private ClassRoomRepository classRoomRepository;

	private boolean isValid(Assignment assignment)
	{
		if (assignment.getTeacher() == null) return false;
		if (assignment.getClassRoom() == null) return false;
		if (assignment.getSubject() == null || assignment.getSubject().isEmpty()) return false;
		if (assignment.getTitle() == null || assignment.getTitle().isEmpty()) return false;
		if (assignment.getDescription() == null || assignment.getDescription().isEmpty()) return false;
		if (assignment.getDeadline() == null) return false;
		return true;
	}

	public void add(AssignmentJson json) throws IllegalArgumentException
	{
		Assignment assignment = convert(json);

		if (assignment.getCreatedAt() == null)
		{
			assignment.setCreatedAt(Date.from(Instant.now()));
		}
		if (isValid(assignment)) assignmentRepository.save(assignment);
		else throw new IllegalArgumentException("At AssignmentService::add(): A necessary field is empty!");
	}

	public List<AssignmentJson> getByGrade(String grade)
	{
		return assignmentRepository.findByClassRoom_IDOrderByDeadlineAsc(grade).stream().map(this::convert).toList();
	}

	public List<AssignmentJson> getByTeacher(UUID teacherId)
	{
		return assignmentRepository.findByTeacher_IDOrderByCreatedAtDesc(teacherId).stream().map(this::convert).toList();
	}

	public void update(UUID assignmentId, AssignmentJson update) throws IllegalArgumentException
	{
		Assignment assignment = assignmentRepository.findById(assignmentId)
			.orElseThrow(() -> new IllegalArgumentException("At AssignmentService::update(): Assignment not found!"));

		if (gradeRepository.countByAssignmentId(assignmentId) > 0)
		{
			throw new IllegalArgumentException("At AssignmentService::update(): Grades already posted!");
		}

		if (update.getTeacherID() != null && !update.getTeacherID().isEmpty())
		{
			Teacher teacher = teacherRepository.findById(UUID.fromString(update.getTeacherID()))
				.orElseThrow(() -> new IllegalArgumentException("At AssignmentService::update(): Teacher not found!"));
			assignment.setTeacher(teacher);
		}
		if (update.getClassRoom() != null) assignment.setClassRoom(classRoomRepository.getReferenceById(update.getClassRoom()));
		if (update.getSubject() != null) assignment.setSubject(update.getSubject());
		if (update.getTitle() != null) assignment.setTitle(update.getTitle());
		if (update.getDescription() != null) assignment.setDescription(update.getDescription());
		if (update.getDeadline() != null && !update.getDeadline().isEmpty())
		{
			assignment.setDeadline(Date.from(Instant.parse(update.getDeadline())));
		}
		if (isValid(assignment))
		{
			assignmentRepository.save(assignment);
			return;
		}
		throw new IllegalArgumentException("At AssignmentService::update(): A necessary field is empty!");
	}

	public void delete(UUID assignmentId) throws IllegalArgumentException
	{
		if (gradeRepository.countByAssignmentId(assignmentId) > 0)
		{
			throw new IllegalArgumentException("At AssignmentService::delete(): Grades already posted!");
		}
		assignmentRepository.deleteById(assignmentId);
	}

	private Assignment convert(AssignmentJson json)
	{
		Assignment assignment = new Assignment();

		if (json.getTeacherID() == null || json.getTeacherID().isEmpty())
		{
			throw new IllegalArgumentException("At AssignmentService::convert(): Missing teacher!");
		}

		assignment.setTeacher(teacherRepository.getReferenceById(UUID.fromString(json.getTeacherID())));
		assignment.setClassRoom(classRoomRepository.getReferenceById(json.getClassRoom()));
		assignment.setSubject(json.getSubject());
		assignment.setTitle(json.getTitle());
		assignment.setDescription(json.getDescription());
		if (json.getDeadline() != null && !json.getDeadline().isEmpty())
		{
			assignment.setDeadline(Date.from(Instant.parse(json.getDeadline())));
		}
		assignment.setCreatedAt(Date.from(Instant.now()));
		return assignment;
	}

	private AssignmentJson convert(Assignment assignment)
	{
		return new AssignmentJson(
			assignment.getID().toString(),
			assignment.getTeacher().getID().toString(),
			assignment.getClassRoom().getID(),
			assignment.getSubject(),
			assignment.getTitle(),
			assignment.getDescription(),
			assignment.getDeadline() != null ? assignment.getDeadline().toInstant().toString() : null,
			assignment.getCreatedAt() != null ? assignment.getCreatedAt().toInstant().toString() : null
		);
	}
}
