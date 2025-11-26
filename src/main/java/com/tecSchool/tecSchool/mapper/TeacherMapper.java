package com.tecSchool.tecSchool.mapper;

import com.tecSchool.tecSchool.dto.TeacherDTO;
import com.tecSchool.tecSchool.dto.UserDTO;
import com.tecSchool.tecSchool.entity.Teacher;

public class TeacherMapper {
	public static TeacherDTO toDTO (Teacher teacher) {
		TeacherDTO dto = new TeacherDTO();

		UserDTO userDTO = new UserDTO();
		userDTO.setId(teacher.getId().toString());
		userDTO.setName(teacher.getName());
		userDTO.setAge(teacher.getAge());
		userDTO.setRole("TEACHER");

		dto.setInfo(userDTO);

		return dto;
	}
}
