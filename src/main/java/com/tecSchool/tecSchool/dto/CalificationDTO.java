package com.tecSchool.tecSchool.dto;

public class CalificationDTO {
	private String subject;
	private double first;
	private double second;
	private double third;

	public double getFirst() {
		return first;
	}
	public void setFirst(double first) {
		this.first = first;
	}

	public double getSecond() {
		return second;
	}
	public void setSecond(double second) {
		this.second = second;
	}

	public double getThird() {
		return third;
	}
	public void setThird(double third) {
		this.third = third;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getSubject() {
		return subject;
	}
}
