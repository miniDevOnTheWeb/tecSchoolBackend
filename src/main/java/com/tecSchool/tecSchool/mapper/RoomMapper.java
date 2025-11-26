package com.tecSchool.tecSchool.mapper;

import java.util.stream.Collectors;

import com.tecSchool.tecSchool.dto.RoomDTO;
import com.tecSchool.tecSchool.entity.Room;

public class RoomMapper {
	public static RoomDTO toDTO(Room room) {
		if (room == null) {
			return null;
		}

		RoomDTO dto = new RoomDTO();
		dto.setId(room.getId().toString());
		dto.setGrade(room.getRoomGrade().name());
		dto.setSection(room.getRoomSection().name());
		dto.setLevel(room.getLevel().name());
		dto.setProm(room.roomProm());
		dto.setTeacher(room.getTeacher().getId().toString());

		if (room.getSubjects() != null) {
			dto.setSubjects(
					room.getSubjects()
							.stream()
							.map(SubjectMapper::toDTO)
							.collect(Collectors.toList())
			);
		}

		return dto;
	}
}
