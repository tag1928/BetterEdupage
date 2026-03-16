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
	private String ID;
	private List<GradeJson> grades;
	private String classRoom;
	private String name;
	private String surname;
	private String username;
	private String password;
	private String email;
	private String phoneNumber;
	private String parentEmail;
	private String parentPhoneNumber;
}
