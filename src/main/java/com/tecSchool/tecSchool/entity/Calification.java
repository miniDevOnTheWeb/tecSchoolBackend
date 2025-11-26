package com.tecSchool.tecSchool.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity(name = "calification")
@Table(name = "califications")
public class Calification {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
	@JoinColumn(name = "student_id")
    private Student student;

	@ManyToOne
	@JoinColumn(name = "subject_id")
    private Subject subject;

    @Column(name = "first", nullable = true)
    private Double first = 0.0;

    @Column(name = "second", nullable = true)
    private Double second = 0.0;

    @Column(name = "third", nullable = true)
    private Double third = 0.0;

	@Column(name = "modifiedFirst", nullable = true)
	private boolean modifiedFirst = false;

	@Column(name = "modified_second", nullable = true)
	private boolean modifiedSecond = false;

	@Column(name = "modifiedThird", nullable = true)
	private boolean modifiedThird = false;

	public boolean isModified () { return modifiedFirst || modifiedSecond || modifiedThird; }
	public boolean getModifiedFirst () { return modifiedFirst; }
	public boolean getModifiedSecond () { return modifiedSecond; }
	public boolean getModifiedThird () { return modifiedThird; }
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

	public void setModifiedFirst (boolean modified) {this.modifiedFirst = modified;}
	public void setModifiedSecond (boolean modified) {this.modifiedSecond = modified;}
	public void setModifiedThird (boolean modified) {this.modifiedThird = modified;}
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
