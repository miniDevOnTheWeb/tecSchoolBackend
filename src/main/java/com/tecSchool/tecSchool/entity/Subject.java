package com.tecSchool.tecSchool.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity(name = "subject")
@Table(name = "subjects")
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

	@OneToMany(mappedBy = "subject")
	private List<Calification> califications = new ArrayList<>();

    @Column(name = "name", nullable = false, unique = false)
    private String name;

	@ManyToMany(mappedBy = "subjects")
	private List<Room> rooms = new ArrayList<>();

	public void setRooms(List<Room> rooms) {
		this.rooms = rooms;
	}

	public List<Room> getRooms() {
		return rooms;
	}

	public List<Calification> getCalifications() {
		return califications;
	}
	public void setCalifications(List<Calification> califications) {
		this.califications = califications;
	}
	public UUID getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public void setId(UUID id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
}
