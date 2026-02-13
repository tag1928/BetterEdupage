package com.education.betteredupage.service;

import com.education.betteredupage.entity.Teacher;
import com.education.betteredupage.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TeacherService
{
	@Autowired
	private TeacherRepository teacherRepository;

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
		if (isValid(teacher)) teacherRepository.save(teacher);
		else throw new IllegalArgumentException("At TeacherService::add(): A necessary field is empty!");
	}
}