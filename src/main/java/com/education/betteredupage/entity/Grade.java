package com.education.betteredupage.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

//This is a grade for an assignment, not a grade a students learns in.

@Entity(name = "grade")
@Getter
@Setter
public class Grade
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(nullable = false) private Long ID;

	@ManyToOne
	@JoinColumn(name = "student_id")
	private Student student;

	@Column(nullable = false) private String subject;
	@Column(nullable = false) private Integer gradeValue;
}