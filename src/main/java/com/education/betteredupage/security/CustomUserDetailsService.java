package com.education.betteredupage.security;

import com.education.betteredupage.entity.SchoolDirector;
import com.education.betteredupage.entity.Student;
import com.education.betteredupage.entity.Teacher;
import com.education.betteredupage.repository.SchoolDirectorRepository;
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

	@Autowired
	private SchoolDirectorRepository schoolDirectorRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
	{
		SchoolDirector director = schoolDirectorRepository.findByUsername(username).orElse(null);
		if (director != null && director.isActive())
		{
			return User.withUsername(director.getUsername())
				.password(director.getPassword())
				.roles("DIRECTOR")
				.build();
		}

		Teacher teacher = teacherRepository.findByUsername(username).orElse(null);
		if (teacher != null && teacher.isActive())
		{
			return User.withUsername(teacher.getUsername())
				.password(teacher.getPassword())
				.roles("TEACHER")
				.build();
		}

		Student student = studentRepository.findByUsername(username).orElse(null);
		if (student != null && student.isActive())
		{
			return User.withUsername(student.getUsername())
				.password(student.getPassword())
				.roles("STUDENT")
				.build();
		}

		throw new UsernameNotFoundException("User not found");
	}
}
