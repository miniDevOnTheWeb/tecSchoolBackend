package com.tecSchool.tecSchool.mapper;

import com.tecSchool.tecSchool.dto.*;
import com.tecSchool.tecSchool.entity.Student;

public class StudentMapper {

	public static StudentDTO toDTO(Student student) {
		StudentDTO dto = new StudentDTO();

		UserDTO userDTO = new UserDTO();
		userDTO.setId(student.getId().toString());
		userDTO.setName(student.getName());
		userDTO.setAge(student.getAge());
		userDTO.setRole("STUDENT");

		dto.setInfo(userDTO);

//		dto.setCalifications(
//				student.getCalifications()
//						.stream()
//						.map(CalificationMapper::toDTO)
//						.collect(Collectors.toList())
//		);
		dto.setProm(student.studentProm());
		dto.setRoomId(student.getRoom() != null ? student.getRoom().getId().toString() : null);

		return dto;
	}
}
