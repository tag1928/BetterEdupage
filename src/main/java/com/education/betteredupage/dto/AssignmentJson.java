package com.education.betteredupage.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class AssignmentJson
{
	private String ID;
	private String teacherID;
	private String classRoom;
	private String subject;
	private String title;
	private String description;
	private String deadline;
	private String createdAt;
}
