package com.tecSchool.tecSchool.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity(name = "teacher")
@Table(name = "teachers")
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name", nullable = false, unique = false)
    private String name;

    @Column(name = "password", nullable = false, unique = false)
    private String password;

    @Column(name = "key", nullable = false, unique = false)
    private String key;

    @Column(name = "age", nullable = false, unique = false)
    private Integer age;

    public UUID getId(){return id;}
    public void setId(UUID id){this.id=id;}
    public String getName(){return name;}
    public void setName(String name){this.name=name;}
    public String getPassword(){return password;}
    public void setPassword(String password){this.password=password;}
    public String getKey(){return key;}
    public void setKey(String key){this.key=key;}
    public Integer getAge(){return age;}
    public void setAge(Integer age){this.age=age;}
}
