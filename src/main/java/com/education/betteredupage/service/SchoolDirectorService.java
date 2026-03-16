package com.education.betteredupage.service;

import com.education.betteredupage.dto.DirectorRegistrationJson;
import com.education.betteredupage.entity.School;
import com.education.betteredupage.entity.SchoolDirector;
import com.education.betteredupage.repository.SchoolDirectorRepository;
import com.education.betteredupage.repository.SchoolRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class SchoolDirectorService
{
	@Autowired
	private SchoolRepository schoolRepository;

	@Autowired
	private SchoolDirectorRepository schoolDirectorRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	private SchoolDirector extractDirector(DirectorRegistrationJson json)
	{
		SchoolDirector director = new SchoolDirector();

		director.setName(json.getName());
		director.setSurname(json.getSurname());
		director.setPhoneNumber(json.getPhoneNumber());
		director.setEmail(json.getEmail());
		director.setUsername(json.getUsername());
		director.setPassword(passwordEncoder.encode(json.getPassword()));

		return director;
	}

	private School extractSchool(DirectorRegistrationJson json)
	{
		School school = new School();

		school.setName(json.getSchoolName());
		school.setAddress(json.getSchoolAddress());
		school.setActive(true);

		return school;
	}

	@Transactional
	public void register(DirectorRegistrationJson json) throws IllegalArgumentException
	{
		if (json.getSchoolName() == null || json.getSchoolName().isEmpty())
		{
			throw new IllegalArgumentException("At SchoolDirectorService::register(): Missing school name!");
		}
		if (json.getSchoolAddress() == null || json.getSchoolAddress().isEmpty())
		{
			throw new IllegalArgumentException("At SchoolDirectorService::register(): Missing school address!");
		}
		if (json.getName() == null || json.getName().isEmpty())
		{
			throw new IllegalArgumentException("At SchoolDirectorService::register(): Missing director name!");
		}
		if (json.getSurname() == null || json.getSurname().isEmpty())
		{
			throw new IllegalArgumentException("At SchoolDirectorService::register(): Missing director surname!");
		}
		if (json.getPhoneNumber() == null || json.getPhoneNumber().isEmpty())
		{
			throw new IllegalArgumentException("At SchoolDirectorService::register(): Missing director phone number!");
		}
		if (schoolRepository.findByName(json.getSchoolName()).isPresent())
		{
			throw new IllegalArgumentException("At SchoolDirectorService::register(): School already exists!");
		}
		if (json.getUsername() == null || json.getUsername().isEmpty())
		{
			throw new IllegalArgumentException("At SchoolDirectorService::register(): Missing username!");
		}
		if (json.getEmail() == null || json.getEmail().isEmpty())
		{
			throw new IllegalArgumentException("At SchoolDirectorService::register(): Missing email!");
		}
		if (json.getPassword() == null || json.getPassword().isEmpty())
		{
			throw new IllegalArgumentException("At SchoolDirectorService::register(): Missing password!");
		}
		if (schoolDirectorRepository.findByUsername(json.getUsername()).isPresent())
		{
			throw new IllegalArgumentException("At SchoolDirectorService::register(): Username already exists!");
		}
		if (schoolDirectorRepository.findByEmail(json.getEmail()).isPresent())
		{
			throw new IllegalArgumentException("At SchoolDirectorService::register(): Email already exists!");
		}

		School school = extractSchool(json);

		schoolRepository.save(school);

		SchoolDirector director = extractDirector(json);
		director.setSchool(school);

		schoolDirectorRepository.save(director);
	}

	public SchoolDirector findByUsername(String username) throws IllegalArgumentException
	{
		return schoolDirectorRepository.findByUsername(username)
			.orElseThrow(() -> new IllegalArgumentException("At SchoolDirectorService::findByUsername(): Username not found!"));
	}
}
