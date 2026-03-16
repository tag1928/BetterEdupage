package com.education.betteredupage.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity(name = "school")
@Getter
@Setter
public class School
{
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(nullable = false) private UUID ID;

	@Column(nullable = false) private String name;
	@Column(nullable = false) private String address;
	@Column(nullable = false) private boolean active;
}
