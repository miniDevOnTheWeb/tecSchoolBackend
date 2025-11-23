package com.tecSchool.tecSchool.entity;

import com.tecSchool.tecSchool.enums.Grade;
import com.tecSchool.tecSchool.enums.Level;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity(name = "room")
@Table(name = "rooms")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "room_grade")
    private Grade roomGrade;

    @Column(name = "room_section")
    private String roomSection;

    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Student> students = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(name = "level")
    private Level level;

    @ManyToOne
    @JoinColumn(name = "teacherId")
    private Teacher teacher;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "room_subjects",
            joinColumns = @JoinColumn(name = "room_id"),
            inverseJoinColumns = @JoinColumn(name = "subject_id")
    )
    private List<Subject> subjects = new ArrayList<>();

    public void setSubjects(List<Subject> subjects) {
        this.subjects = subjects;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public UUID getId() {
        return id;
    }

    public Grade getRoomGrade() {
        return roomGrade;
    }

    public List<Student> getStudents() {
        return students;
    }

    public String getRoomSection() {
        return roomSection;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setRoomGrade(Grade roomGrade) {
        this.roomGrade = roomGrade;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public void setRoomSection(String roomSection) {
        this.roomSection = roomSection;
    }

    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
    }
}
