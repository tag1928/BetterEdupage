package com.education.betteredupage.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class SchoolJson
{
	private String ID;
	private String name;
	private String address;
	private Boolean active;
}
