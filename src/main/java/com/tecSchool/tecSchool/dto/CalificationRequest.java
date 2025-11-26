package com.tecSchool.tecSchool.dto;

import jakarta.validation.constraints.NotNull;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

public class CalificationRequest {
    @NotNull(message = "El archivo de notas es obligatorio")
    private MultipartFile file;

//    @NotNull(message = "El aula es obligatoria")
//    private UUID roomId;
//
//	@NotNull(message = "La materia es obligatoria")
//	private UUID subjectId;
//
//	@NotNull(message = "El trimestre es obligatorio")
//	private int trimester;
//
//	public int getTrimester() {
//		return trimester;
//	}
//	public void setTrimester(int trimester) {
//		this.trimester = trimester;
//	}
//
//	public UUID getSubjectId() {
//		return subjectId;
//	}
//	public void setSubjectId(UUID subjectId) {
//		this.subjectId = subjectId;
//	}
//
//	public UUID getRoomId() {
//        return roomId;
//    }
    public MultipartFile getFile() {
        return file;
    }
//
//    public void setRoomId(UUID roomId) {
//        this.roomId = roomId;
//    }
    public void setFile(MultipartFile file) {
        this.file = file;
    }
}
