package com.education.betteredupage.service;

import com.education.betteredupage.dto.TeacherJson;
import com.education.betteredupage.entity.ClassRoom;
import com.education.betteredupage.entity.Teacher;
import com.education.betteredupage.repository.ClassRoomRepository;
import com.education.betteredupage.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Service
public class TeacherService
{
	@Autowired
	private TeacherRepository teacherRepository;

	@Autowired
	private ClassRoomRepository classRoomRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	private boolean isValid(Teacher teacher)
	{
		if (teacher.getName() == null || teacher.getName().isEmpty()) return false;
		if (teacher.getSurname() == null || teacher.getSurname().isEmpty()) return false;
		if (teacher.getTeachesSubject() == null || teacher.getTeachesSubject().isEmpty()) return false;
		if (teacher.getPhoneNumber() == null || teacher.getPhoneNumber().isEmpty()) return false;
		if (teacher.getEmail() == null || teacher.getEmail().isEmpty()) return false;
		if (teacher.getUsername() == null || teacher.getUsername().isEmpty()) return false;
		if (teacher.getPassword() == null || teacher.getPassword().isEmpty()) return false;

		return true;
	}

	private Teacher convert(TeacherJson teacherJson)
	{
		Teacher teacher = new Teacher();
		teacher.setName(teacherJson.getName());
		teacher.setSurname(teacherJson.getSurname());
		teacher.setTeachesSubject(teacherJson.getTeachesSubject());
		teacher.setPhoneNumber(teacherJson.getPhoneNumber());
		teacher.setEmail(teacherJson.getEmail());
		teacher.setUsername(teacherJson.getUsername());
		if (teacherJson.getPassword() != null)
		{
			teacher.setPassword(passwordEncoder.encode(teacherJson.getPassword()));
		}
		if (teacherJson.getClassRooms() != null)
		{
			teacher.setClassRooms(
				teacherJson.getClassRooms().stream()
					.map(classRoomRepository::getReferenceById)
					.toList()
			);
		}
		teacher.setActive(true);
		return teacher;
	}

	private TeacherJson convert(Teacher teacher)
	{
		List<String> classRooms = teacher.getClassRooms() == null
			? Collections.emptyList()
			: teacher.getClassRooms().stream().map(ClassRoom::getID).toList();

		return new TeacherJson(
			teacher.getID().toString(),
			teacher.getName(),
			teacher.getSurname(),
			teacher.getTeachesSubject(),
			teacher.getPhoneNumber(),
			teacher.getEmail(),
			teacher.getUsername(),
			null,
			teacher.isActive(),
			classRooms
		);
	}

	public void add(TeacherJson teacherJson) throws IllegalArgumentException
	{
		Teacher teacher = convert(teacherJson);
		if (isValid(teacher)) teacherRepository.save(teacher);
		else throw new IllegalArgumentException("At TeacherService::add(): A necessary field is empty!");
	}

	public java.util.List<TeacherJson> getByActive(boolean active)
	{
		return teacherRepository.findByActiveOrderByIDAsc(active)
			.stream()
			.map(this::convert)
			.toList();
	}

	public TeacherJson getByID(UUID ID) throws IllegalArgumentException
	{
		Teacher teacher = teacherRepository.findById(ID).orElseThrow(() -> new IllegalArgumentException("At TeacherService::getByID(): Teacher not found!"));

		return convert(teacher);
	}

	public TeacherJson getByUsername(String username)
	{
		if (username == null || username.isEmpty())
		{
			throw new IllegalArgumentException("At TeacherService::getByUsername(): Missing username!");
		}
		Teacher teacher = teacherRepository.findByUsername(username)
			.filter(Teacher::isActive)
			.orElseThrow(() -> new IllegalArgumentException("At TeacherService::getByUsername(): Teacher not found!"));
		return convert(teacher);
	}

	public void update(java.util.UUID teacherId, TeacherJson update) throws IllegalArgumentException
	{
		Teacher teacher = teacherRepository.findById(teacherId)
			.orElseThrow(() -> new IllegalArgumentException("At TeacherService::update(): Teacher not found!"));

		if (update.getName() != null) teacher.setName(update.getName());
		if (update.getSurname() != null) teacher.setSurname(update.getSurname());
		if (update.getTeachesSubject() != null) teacher.setTeachesSubject(update.getTeachesSubject());
		if (update.getPhoneNumber() != null) teacher.setPhoneNumber(update.getPhoneNumber());
		if (update.getEmail() != null) teacher.setEmail(update.getEmail());
		if (update.getUsername() != null) teacher.setUsername(update.getUsername());
		if (update.getPassword() != null && !update.getPassword().isEmpty())
		{
			teacher.setPassword(passwordEncoder.encode(update.getPassword()));
		}
		if (update.getClassRooms() != null)
		{
			teacher.setClassRooms(
				update.getClassRooms().stream()
					.map(classRoomRepository::getReferenceById)
					.toList()
			);
		}
		if (isValid(teacher))
		{
			teacherRepository.save(teacher);
			return;
		}
		throw new IllegalArgumentException("At TeacherService::update(): A necessary field is empty!");
	}

	public void deactivate(java.util.UUID teacherId)
	{
		Teacher teacher = teacherRepository.findById(teacherId)
			.orElseThrow(() -> new IllegalArgumentException("At TeacherService::deactivate(): Teacher not found!"));
		teacher.setActive(false);
		teacherRepository.save(teacher);
	}

	public void delete(java.util.UUID teacherId)
	{
		Teacher teacher = teacherRepository.findById(teacherId)
			.orElseThrow(() -> new IllegalArgumentException("At TeacherService::delete(): Teacher not found!"));
		if (teacher.isActive())
		{
			throw new IllegalArgumentException("At TeacherService::delete(): Teacher must be deactivated first!");
		}
		teacherRepository.delete(teacher);
	}
}
