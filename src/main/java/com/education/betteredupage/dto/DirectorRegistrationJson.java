package com.education.betteredupage.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class DirectorRegistrationJson
{
	private String schoolName;
	private String schoolAddress;
	private String name;
	private String surname;
	private String phoneNumber;
	private String email;
	private String username;
	private String password;
}
