package com.tecSchool.tecSchool.dto;

import com.tecSchool.tecSchool.entity.Subject;
import com.tecSchool.tecSchool.enums.Grade;
import com.tecSchool.tecSchool.enums.Level;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public class RoomRequest {
    @NotNull(message = "El grado es obligatorio")
    private Grade grade;

    @NotNull(message = "El ciclo del grado no puede estar vacio")
    private Level level;

    @NotBlank(message = "La seccion del grado es obligatoria")
    private String section;

    @NotBlank(message = "El responsable es obligatorio")
    private UUID teacherId;

    @NotEmpty(message = "Las materias son obligatorias")
    private List<Subject> subjects;

    public UUID getTeacherId() {
        return teacherId;
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<Subject> subjects) {
        this.subjects = subjects;
    }

    public void setTeacherId(UUID teacherId) {
        this.teacherId = teacherId;
    }

    public Grade getGrade() {
        return grade;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public Level getLevel() {
        return level;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    public void setLevel(Level level) {
        this.level = level;
    }
}
