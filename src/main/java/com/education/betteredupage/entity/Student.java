package com.education.betteredupage.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity(name = "student")
@Getter
@Setter
public class Student
{
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(nullable = false) private UUID ID;

	@OneToMany(mappedBy = "student")
	private List<Grade> grades;

	@Column(nullable = false) private String name;
	@Column(nullable = false) private String surname;
	@Column(nullable = false) private String classRoom;
	@Column(nullable = false) private String username;
	@Column(nullable = false) private String password;
	@Column(nullable = false) private String parentEmail;
	@Column(nullable = false) private int parentPhoneNumber;
}