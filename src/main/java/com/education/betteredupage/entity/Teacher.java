package com.education.betteredupage.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity(name = "teacher")
@Getter
@Setter
public class Teacher
{
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(nullable = false) private UUID ID;

	@ManyToMany
	@JoinTable(
		name = "teacher_class",
		joinColumns = @JoinColumn(name = "teacher_id"),
		inverseJoinColumns = @JoinColumn(name = "class_id")
	)
	private List<ClassRoom> classRooms;

	@Column(nullable = false) private String name;
	@Column(nullable = false) private String surname;
	@Column(nullable = false) private String teachesSubject;
	@Column(nullable = false) private String phoneNumber;
	@Column(nullable = false, unique = true) private String email;
	@Column(nullable = false, unique = true) private String username;
	@Column(nullable = false) private String password;
	@Column(nullable = false) private boolean active;
}
