package com.tecSchool.tecSchool.dto;

import java.util.UUID;

public class ModifyCalificationRequest {
	private double nota;
	private int trimester;
	private UUID subjectId;
	private UUID studentId;

	public UUID getSubjectId() {
		return subjectId;
	}
	public int getTrimester() {
		return trimester;
	}
	public double getNota() {
		return nota;
	}
	public UUID getStudentId() {
		return studentId;
	}

	public void setSubjectId(UUID subjectId) {
		this.subjectId = subjectId;
	}
	public void setTrimester(int trimester) {
		this.trimester = trimester;
	}
	public void setNota(double nota) {
		this.nota = nota;
	}
	public void setStudentId(UUID studentId) {
		this.studentId = studentId;
	}
}
