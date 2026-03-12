package com.education.betteredupage.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class StudentJson
{
	private List<GradeJson> grades;
	private String name;
	private String surname;
	private String classRoom;
	private String username;
	private String password;
	private String parentEmail;
	private Integer parentPhoneNumber;
}
