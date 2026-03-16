package com.education.betteredupage.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class SchoolDirectorJson
{
	private String ID;
	private String schoolID;
	private String name;
	private String surname;
	private String phoneNumber;
	private String email;
	private String username;
	private String password;
	private Boolean active;
}
