package com.education.betteredupage.security;

import com.education.betteredupage.entity.Student;
import com.education.betteredupage.entity.Teacher;
import com.education.betteredupage.repository.StudentRepository;
import com.education.betteredupage.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService
{
	@Autowired
	private TeacherRepository teacherRepository;

	@Autowired
	private StudentRepository studentRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
	{
		Teacher teacher = teacherRepository.findByUsername(username).orElse(null);
		if (teacher != null)
		{
			return User.withUsername(teacher.getUsername())
				.password(teacher.getPassword())
				.roles("TEACHER")
				.build();
		}

		Student student = studentRepository.findByUsername(username).orElse(null);
		if (student != null)
		{
			return User.withUsername(student.getUsername())
				.password(student.getPassword())
				.roles("STUDENT")
				.build();
		}

		throw new UsernameNotFoundException("User not found");
	}
}
