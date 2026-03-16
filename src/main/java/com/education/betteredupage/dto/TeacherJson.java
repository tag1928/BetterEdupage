package com.education.betteredupage.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
public class TeacherJson
{
	private String ID;
	private String name;
	private String surname;
	private String teachesSubject;
	private String phoneNumber;
	private String email;
	private String username;
	private String password;
	private Boolean active;
	private List<String> classRooms;
}
