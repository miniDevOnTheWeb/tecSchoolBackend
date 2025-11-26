package com.tecSchool.tecSchool.mapper;

import com.tecSchool.tecSchool.dto.CalificationDTO;
import com.tecSchool.tecSchool.entity.Calification;

public class CalificationMapper {
	public static CalificationDTO toDTO(Calification calification) {
		if (calification == null) {
			return null;
		}

		CalificationDTO dto = new CalificationDTO();
		dto.setSubject(calification.getSubject().getName());
		dto.setFirst(calification.getFirst());
		dto.setSecond(calification.getSecond());
		dto.setThird(calification.getThird());

		return dto;
	}
}
