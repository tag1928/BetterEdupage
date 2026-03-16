package com.education.betteredupage.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class GradeJson
{
	private String studentID;
	private String subject;
	private Integer gradeValue;
	private String assignmentID;
	private String createdAt;
}
