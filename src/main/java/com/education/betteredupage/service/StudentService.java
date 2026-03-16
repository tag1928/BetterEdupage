package com.education.betteredupage.service;

import com.education.betteredupage.dto.GradeJson;
import com.education.betteredupage.dto.StudentJson;
import com.education.betteredupage.entity.Grade;
import com.education.betteredupage.entity.Student;
import com.education.betteredupage.repository.ClassRoomRepository;
import com.education.betteredupage.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class StudentService
{
	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private ClassRoomRepository classRoomRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	private boolean isValid(Student student)
	{
		if (student.getName() == null || student.getName().isEmpty()) return false;
		if (student.getSurname() == null || student.getSurname().isEmpty()) return false;
		if (student.getClassRoom()== null) return false;
		if (student.getUsername() == null || student.getUsername().isEmpty()) return false;
		if (student.getPassword() == null || student.getPassword().isEmpty()) return false;
		if (student.getEmail() == null || student.getEmail().isEmpty()) return false;
		if (student.getPhoneNumber() == null || student.getPhoneNumber().isEmpty()) return false;
		if (student.getParentEmail() == null || student.getParentEmail().isEmpty()) return false;
		if (student.getParentPhoneNumber() == null || student.getParentPhoneNumber().isEmpty()) return false;
		return true;
	}

	private Student convert(StudentJson studentJson)
	{
		Student student = new Student();
		student.setName(studentJson.getName());
		student.setSurname(studentJson.getSurname());
		student.setClassRoom(classRoomRepository.getReferenceById(studentJson.getClassRoom()));
		student.setUsername(studentJson.getUsername());
		if (studentJson.getPassword() != null)
		{
			student.setPassword(passwordEncoder.encode(studentJson.getPassword()));
		}
		student.setEmail(studentJson.getEmail());
		student.setPhoneNumber(studentJson.getPhoneNumber());
		student.setParentEmail(studentJson.getParentEmail());
		student.setParentPhoneNumber(studentJson.getParentPhoneNumber());
		student.setActive(true);
		return student;
	}

	public void add(StudentJson studentJson) throws IllegalArgumentException
	{
		Student student = convert(studentJson);
		if (isValid(student)) studentRepository.save(student);
		else throw new IllegalArgumentException("At StudentService::add(): A necessary field is empty!");
	}

	public StudentJson getByUsername(String username) throws IllegalArgumentException
	{
		if (username == null || username.isEmpty())
		{
			throw new IllegalArgumentException("At StudentService::getByUsername(): Missing username!");
		}

		return studentRepository.findByUsername(username)
			.filter(Student::isActive)
			.map(this::convert)
			.orElseThrow(() -> new IllegalArgumentException("At StudentService::getByUsername(): Student not found!"));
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

	private StudentJson convert(Student student)
	{
		List<GradeJson> grades = student.getGrades() == null
			? Collections.emptyList()
			: student.getGrades().stream().map(this::convert).toList();
		return new StudentJson(
			student.getID().toString(),
			grades,
			student.getClassRoom().getID(),
			student.getName(),
			student.getSurname(),
			student.getUsername(),
			null,
			student.getEmail(),
			student.getPhoneNumber(),
			student.getParentEmail(),
			student.getParentPhoneNumber()
		);
	}

	public List<StudentJson> getAll()
	{
		return studentRepository.findAll().stream().map(this::convert).toList();
	}

	public List<StudentJson> getByClassRoom(String classRoom) throws IllegalArgumentException
	{
		if (classRoom == null || classRoom.isEmpty())
		{
			throw new IllegalArgumentException("At StudentService::getByClassRoom(): Missing classroom!");
		}

		return studentRepository.findByClassRoom_IDAndActiveTrueOrderByIDAsc(classRoom)
			.stream()
			.map(this::convert)
			.toList();
	}

	public List<StudentJson> getByActive(boolean active)
	{
		return studentRepository.findByActiveOrderByIDAsc(active)
			.stream()
			.map(this::convert)
			.toList();
	}

	public List<StudentJson> search(String name, String surname, String classRoom)
	{
		String safeName = name == null ? "" : name;
		String safeSurname = surname == null ? "" : surname;
		String safeClassRoom = classRoom == null ? "" : classRoom;
		return studentRepository
			.findByNameContainingIgnoreCaseAndSurnameContainingIgnoreCaseAndClassRoom_IDContainingIgnoreCaseAndActiveTrueOrderByIDAsc(
				safeName,
				safeSurname,
				safeClassRoom
			)
			.stream()
			.map(this::convert)
			.toList();
	}

	public void update(java.util.UUID studentId, StudentJson update) throws IllegalArgumentException
	{
		Student student = studentRepository.findById(studentId)
			.orElseThrow(() -> new IllegalArgumentException("At StudentService::update(): Student not found!"));

		if (update.getName() != null) student.setName(update.getName());
		if (update.getSurname() != null) student.setSurname(update.getSurname());
		if (update.getClassRoom() != null) student.setClassRoom(classRoomRepository.getReferenceById(update.getClassRoom()));
		if (update.getUsername() != null) student.setUsername(update.getUsername());
		if (update.getPassword() != null && !update.getPassword().isEmpty())
		{
			student.setPassword(passwordEncoder.encode(update.getPassword()));
		}
		if (update.getEmail() != null) student.setEmail(update.getEmail());
		if (update.getPhoneNumber() != null) student.setPhoneNumber(update.getPhoneNumber());
		if (update.getParentEmail() != null) student.setParentEmail(update.getParentEmail());
		if (update.getParentPhoneNumber() != null) student.setParentPhoneNumber(update.getParentPhoneNumber());

		if (isValid(student))
		{
			studentRepository.save(student);
			return;
		}
		throw new IllegalArgumentException("At StudentService::update(): A necessary field is empty!");
	}

	public void deactivate(java.util.UUID studentId)
	{
		Student student = studentRepository.findById(studentId)
			.orElseThrow(() -> new IllegalArgumentException("At StudentService::deactivate(): Student not found!"));
		student.setActive(false);
		studentRepository.save(student);
	}

	public void delete(java.util.UUID studentId)
	{
		Student student = studentRepository.findById(studentId)
			.orElseThrow(() -> new IllegalArgumentException("At StudentService::delete(): Student not found!"));
		if (student.isActive())
		{
			throw new IllegalArgumentException("At StudentService::delete(): Student must be deactivated first!");
		}
		studentRepository.delete(student);
	}
}
