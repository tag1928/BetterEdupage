package com.education.betteredupage.service;

import com.education.betteredupage.entity.Teacher;
import com.education.betteredupage.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TeacherService
{
	@Autowired
	private TeacherRepository teacherRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	private boolean isValid(Teacher teacher)
	{
		if (teacher.getName() == null || teacher.getName().isEmpty()) return false;
		if (teacher.getSurname() == null || teacher.getSurname().isEmpty()) return false;
		if (teacher.getTeachesSubject() == null || teacher.getTeachesSubject().isEmpty()) return false;
		if (teacher.getEmail() == null || teacher.getEmail().isEmpty()) return false;
		if (teacher.getUsername() == null || teacher.getUsername().isEmpty()) return false;
		if (teacher.getPassword() == null || teacher.getPassword().isEmpty()) return false;

		return true;
	}

	public void add(Teacher teacher) throws IllegalArgumentException
	{
		if (teacher.getPassword() != null)
		{
			teacher.setPassword(passwordEncoder.encode(teacher.getPassword()));
		}
		if (isValid(teacher)) teacherRepository.save(teacher);
		else throw new IllegalArgumentException("At TeacherService::add(): A necessary field is empty!");
	}

	public void authenticate(String username, String password) throws IllegalArgumentException
	{
		if (username == null || username.isEmpty() || password == null || password.isEmpty())
		{
			throw new IllegalArgumentException("At TeacherService::authenticate(): Missing credentials!");
		}

		Optional<Teacher> teacher = teacherRepository.findByUsername(username);
		if (teacher.isEmpty() || !passwordEncoder.matches(password, teacher.get().getPassword()))
		{
			throw new IllegalArgumentException("At TeacherService::authenticate(): Invalid credentials!");
		}
	}
}
