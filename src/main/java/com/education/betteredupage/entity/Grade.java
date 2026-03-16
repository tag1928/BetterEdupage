package com.education.betteredupage.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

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

	@ManyToOne
	@JoinColumn(name = "assignment_id")
	private Assignment assignment;

	@Column(nullable = false) private String subject;
	@Column(nullable = false) private Integer gradeValue;
	@Column(nullable = false) private java.util.Date createdAt;
}
