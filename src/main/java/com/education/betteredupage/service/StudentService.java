package com.education.betteredupage.service;

import com.education.betteredupage.entity.Student;
import com.education.betteredupage.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService
{
	@Autowired
	private StudentRepository studentRepository;

	private boolean isValid(Student student)
	{
		if (student.getName() == null || student.getName().isEmpty()) return false;
		if (student.getSurname() == null || student.getSurname().isEmpty()) return false;
		if (student.getGrade()== null || student.getGrade().isEmpty()) return false;
		if (student.getUsername() == null || student.getUsername().isEmpty()) return false;
		if (student.getPassword() == null || student.getPassword().isEmpty()) return false;
		if (student.getParentEmail() == null || student.getParentEmail().isEmpty()) return false;
		if (student.getParentPhoneNumber() == 0) return false;
		return true;
	}

	public void add(Student student) throws IllegalArgumentException
	{
		if (isValid(student)) studentRepository.save(student);
		else throw new IllegalArgumentException("At StudentService::add(): A necessary field is empty!");
	}

	public List<Student> getAll()
	{
		return studentRepository.findAll();
	}
}
