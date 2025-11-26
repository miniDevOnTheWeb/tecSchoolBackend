package com.tecSchool.tecSchool.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "students")
public class Student extends User {
	@ManyToOne
	@JoinColumn(name = "room_id")
	private Room room;

	@OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Calification> califications = new ArrayList<>();

	public Room getRoom() { return room; }
	public void setRoom(Room room) { this.room = room; }

	public List<Calification> getCalifications() { return califications; }
	public void setCalifications(List<Calification> califications) { this.califications = califications; }

	public double studentProm() {
		return califications.stream()
				.filter(Calification::isModified)
				.mapToDouble(c -> {
					double subjectProm = 0;
					int count = 0;

					if (c.getModifiedFirst()) { subjectProm += c.getFirst(); count++; }
					if (c.getModifiedSecond()) { subjectProm += c.getSecond(); count++; }
					if (c.getModifiedThird()) { subjectProm += c.getThird(); count++; }

					return count > 0 ? subjectProm / count : 0;
				})
				.filter(p -> p >= 0)
				.average()
				.orElse(0);
	}
}
