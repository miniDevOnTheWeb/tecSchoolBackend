package com.tecSchool.tecSchool.dto;

import jakarta.validation.constraints.NotNull;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

public class CalificationRequest {
    @NotNull(message = "El archivo de notas es obligatorio")
    private MultipartFile file;

    @NotNull(message = "El aula es obligatoria")
    private UUID roomId;

    @NotNull(message = "El trimeste es obligatorio")
    private int trimester;

    public UUID getRoomId() {
        return roomId;
    }

    public MultipartFile getFile() {
        return file;
    }

    public int getTrimester() {
        return trimester;
    }

    public void setRoomId(UUID roomId) {
        this.roomId = roomId;
    }

    public void setFile(MultipartFile file) {
        this.file = file;
    }

    public void setTrimester(int trimester) {
        this.trimester = trimester;
    }
}
