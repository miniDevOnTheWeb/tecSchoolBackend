package com.tecSchool.tecSchool.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity(name = "calification")
@Table(name = "califications")
public class Calification {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "student_id")
    private Student student;

    @Column(name = "subject_id")
    private Subject subject;

    @Column(name = "first", nullable = false)
    private Double first;

    @Column(name = "second", nullable = false)
    private Double second;

    @Column(name = "third", nullable = false)
    private Double third = 0.0;

    public UUID getId() {
        return id;
    }

    public Student getStudent() {
        return student;
    }

    public Double getFirst() {
        return first;
    }

    public Double getSecond() {
        return second;
    }

    public Subject getSubject() {
        return subject;
    }

    public Double getThird() {
        return third;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public void setFirst(Double first) {
        this.first = first;
    }

    public void setSecond(Double second) {
        this.second = second;
    }

    public void setThird(Double third) {
        this.third = third;
    }
}
