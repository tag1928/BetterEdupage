package com.education.betteredupage.service;

import com.education.betteredupage.dto.GradeJson;
import com.education.betteredupage.dto.StudentJson;
import com.education.betteredupage.entity.Grade;
import com.education.betteredupage.entity.Student;
import com.education.betteredupage.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService
{
	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	private boolean isValid(Student student)
	{
		if (student.getName() == null || student.getName().isEmpty()) return false;
		if (student.getSurname() == null || student.getSurname().isEmpty()) return false;
		if (student.getClassRoom()== null || student.getClassRoom().isEmpty()) return false;
		if (student.getUsername() == null || student.getUsername().isEmpty()) return false;
		if (student.getPassword() == null || student.getPassword().isEmpty()) return false;
		if (student.getParentEmail() == null || student.getParentEmail().isEmpty()) return false;
		if (student.getParentPhoneNumber() == 0) return false;
		return true;
	}

	private Student convert(StudentJson studentJson)
	{
		Student student = new Student();
		student.setName(studentJson.getName());
		student.setSurname(studentJson.getSurname());
		student.setClassRoom(studentJson.getClassRoom());
		student.setUsername(studentJson.getUsername());
		if (studentJson.getPassword() != null)
		{
			student.setPassword(passwordEncoder.encode(studentJson.getPassword()));
		}
		student.setParentEmail(studentJson.getParentEmail());
		if (studentJson.getParentPhoneNumber() != null)
		{
			student.setParentPhoneNumber(studentJson.getParentPhoneNumber());
		}
		return student;
	}

	public void add(StudentJson studentJson) throws IllegalArgumentException
	{
		Student student = convert(studentJson);
		if (isValid(student)) studentRepository.save(student);
		else throw new IllegalArgumentException("At StudentService::add(): A necessary field is empty!");
	}

	public void authenticate(String username, String password) throws IllegalArgumentException
	{
		if (username == null || username.isEmpty() || password == null || password.isEmpty())
		{
			throw new IllegalArgumentException("At StudentService::authenticate(): Missing credentials!");
		}

		Optional<Student> student = studentRepository.findByUsername(username);
		if (student.isEmpty() || !passwordEncoder.matches(password, student.get().getPassword()))
		{
			throw new IllegalArgumentException("At StudentService::authenticate(): Invalid credentials!");
		}
	}

	public Student getByUsername(String username) throws IllegalArgumentException
	{
		if (username == null || username.isEmpty())
		{
			throw new IllegalArgumentException("At StudentService::getByUsername(): Missing username!");
		}

		return studentRepository.findByUsername(username)
			.orElseThrow(() -> new IllegalArgumentException("At StudentService::getByUsername(): Student not found!"));
	}

	private GradeJson convert(Grade grade)
	{
		return new GradeJson(
			grade.getStudent().getID().toString(),
			grade.getSubject(),
			grade.getGradeValue()
		);
	}

	private StudentJson convert(Student student)
	{
		List<GradeJson> grades = student.getGrades() == null
			? Collections.emptyList()
			: student.getGrades().stream().map(this::convert).toList();
		return new StudentJson(
			grades,
			student.getName(),
			student.getSurname(),
			student.getClassRoom(),
			null,
			null,
			null,
			null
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

		return studentRepository.findByClassRoomOrderByIDAsc(classRoom)
			.stream()
			.map(this::convert)
			.toList();
	}
}
