package com.tecSchool.tecSchool.dto;

import jakarta.validation.constraints.NotBlank;

public class SubjectRequest {
    @NotBlank(message = "La materia debe de tener un nombre")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
