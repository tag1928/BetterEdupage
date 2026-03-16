package com.education.betteredupage.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@Entity(name = "assignment")
@Getter
@Setter
public class Assignment
{
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(nullable = false) private UUID ID;

	@ManyToOne
	@JoinColumn(name = "teacher_id")
	private Teacher teacher;

	@ManyToOne
	@JoinColumn(name = "class_room")
	private ClassRoom classRoom;

	@Column(nullable = false) private String subject;
	@Column(nullable = false) private String title;
	@Column(nullable = false) private String description;
	@Column(nullable = false) private Date deadline;
	@Column(nullable = false) private Date createdAt;
}
