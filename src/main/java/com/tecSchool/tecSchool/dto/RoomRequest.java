package com.tecSchool.tecSchool.dto;

import com.tecSchool.tecSchool.entity.Subject;
import com.tecSchool.tecSchool.enums.Grade;
import com.tecSchool.tecSchool.enums.Level;
import com.tecSchool.tecSchool.enums.Section;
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

    @NotNull(message = "La seccion del grado es obligatoria")
    private Section section;

    @NotNull(message = "El responsable es obligatorio")
    private UUID teacherId;

    @NotEmpty(message = "Las materias son obligatorias")
    private List<UUID> subjects;

    public UUID getTeacherId() {
        return teacherId;
    }

    public List<UUID> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<UUID> subjects) {
        this.subjects = subjects;
    }

    public void setTeacherId(UUID teacherId) {
        this.teacherId = teacherId;
    }

    public Grade getGrade() {
        return grade;
    }

    public Section getSection() {
        return section;
    }

    public void setSection(Section section) {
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
