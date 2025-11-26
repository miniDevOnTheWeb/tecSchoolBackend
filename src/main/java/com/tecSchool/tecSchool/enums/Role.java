package com.tecSchool.tecSchool.enums;

public enum Role {
	ADMIN("ADMIN"),
	TEACHER("TEACHER"),
	STUDENT("STUDENT");

	private final String label;

	Role (String label) { this.label = label; }

	public String getLabel() {
		return label;
	}
}
