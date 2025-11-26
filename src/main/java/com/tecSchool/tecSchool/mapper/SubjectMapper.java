package com.tecSchool.tecSchool.mapper;

import com.tecSchool.tecSchool.dto.SubjectDTO;
import com.tecSchool.tecSchool.entity.Subject;

public class SubjectMapper {
	public static SubjectDTO toDTO (Subject subject) {
		SubjectDTO dto = new SubjectDTO();

		dto.setName(subject.getName());
		dto.setId(subject.getId().toString());

		return dto;
	}
}
