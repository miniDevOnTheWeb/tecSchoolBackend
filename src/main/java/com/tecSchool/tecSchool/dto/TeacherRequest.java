package com.tecSchool.tecSchool.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TeacherRequest {
    @NotBlank(message = "El nombre es obligatorio")
    private String name;

    @NotBlank(message = "La contrasena no puede estar vacia")
    private String password;

    @NotBlank(message = "La llave de acceso no puede estar vacia")
    private String key;

    @NotNull(message = "La edad no puede estar vacia")
    @Max(value = 90, message = "La edad no puede ser mayor a 90")
    @Min(value = 18, message = "La edad no puede ser menor a 18")
    private Integer age;

    public String getName() {
        return name;
    }

    public String getKey() {
        return key;
    }

    public Integer getAge() {
        return age;
    }

    public String getPassword() {
        return password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setKey(String key) {
        this.key = key;
    }
}
