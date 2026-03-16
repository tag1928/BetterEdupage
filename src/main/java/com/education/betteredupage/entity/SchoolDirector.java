package com.education.betteredupage.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity(name = "school_director")
@Getter
@Setter
public class SchoolDirector
{
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(nullable = false) private UUID ID;

	@ManyToOne
	@JoinColumn(name = "school_id")
	private School school;

	@Column(nullable = false) private String name;
	@Column(nullable = false) private String surname;
	@Column(nullable = false) private String phoneNumber;
	@Column(nullable = false, unique = true) private String email;
	@Column(nullable = false, unique = true) private String username;
	@Column(nullable = false) private String password;
	@Column(nullable = false) private boolean active;
}
