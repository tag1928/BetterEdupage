package com.education.betteredupage.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity(name = "teacher")
@Getter
@Setter
public class Teacher
{
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(nullable = false) private UUID ID;

	@Column(nullable = false) private String name;
	@Column(nullable = false) private String surname;
	@Column(nullable = false) private String teachesSubject;
	@Column(nullable = false) private String email;
	@Column(nullable = false) private String username;
	@Column(nullable = false) private String password;
}