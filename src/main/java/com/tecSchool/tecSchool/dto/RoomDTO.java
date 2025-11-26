package com.tecSchool.tecSchool.dto;

import java.util.List;

public class RoomDTO {

	private String id;
	private String grade;
	private String section;
	private String level;
	private double prom;
	private String teacher;
	private List<SubjectDTO> subjects;

	public String getId() { return id; }
	public void setId(String id) { this.id = id; }

	public String getGrade() { return grade; }
	public void setGrade(String grade) { this.grade = grade; }

	public String getSection() { return section; }
	public void setSection(String section) { this.section = section; }

	public String getLevel() { return level; }
	public void setLevel(String level) { this.level = level; }

	public double getProm() { return prom; }
	public void setProm(double prom) { this.prom = prom; }

	public String getTeacher() { return teacher; }
	public void setTeacher(String teacher) { this.teacher = teacher; }

	public List<SubjectDTO> getSubjects() { return subjects; }
	public void setSubjects(List<SubjectDTO> subjects) { this.subjects = subjects; }
}
