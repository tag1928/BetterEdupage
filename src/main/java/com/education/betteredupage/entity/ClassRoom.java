package com.education.betteredupage.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity(name = "class")
@Getter
@Setter
public class ClassRoom
{
	@Id
	@Column(nullable = false) private String ID;

	@OneToMany(mappedBy = "classRoom")
	private List<Student> students;
}