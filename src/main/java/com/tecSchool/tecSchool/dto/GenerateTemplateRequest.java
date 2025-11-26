package com.tecSchool.tecSchool.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public class GenerateTemplateRequest {
	@NotNull(message = "La materia es obligatoria")
	private UUID subjectId;

	@NotNull(message = "El aula es obligatoria")
	private UUID roomId;

	@NotNull(message = "El trimestre es obligatorio")
	private int trimester;

	public int getTrimester() {
		return trimester;
	}
	public void setTrimester(int trimester) {
		this.trimester = trimester;
	}

	public UUID getSubjectId() {
		return subjectId;
	}
	public void setSubjectId(UUID subjectId) {
		this.subjectId = subjectId;
	}

	public UUID getRoomId() {
		return roomId;
	}
	public void setRoomId(UUID roomId) {
		this.roomId = roomId;
	}
}
