package com.tecSchool.tecSchool.enums;

import com.fasterxml.jackson.annotation.JsonValue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public enum Grade {

    PRIMERO("Primero"),
    SEGUNDO("Segundo"),
    TERCERO("Tercero"),
    CUARTO("Cuarto"),
    QUINTO("Quinto"),
    SEXTO("Sexto"),
    SEPTIMO("Séptimo"),
    OCTAVO("Octavo"),
    NOVENO("Noveno"),
    PRIMER_ANO_BACHILLERATO("Primer Año Bachillerato"),
    SEGUNDO_ANO_BACHILLERATO("Segundo Año Bachillerato"),
    TERCER_ANO_BACHILLERATO("Tercer Año Bachillerato");

    private final String label;

    Grade(String label){
        this.label = label;
    }

    @JsonValue
    public String getLabel(){
        return label;
    }

	public static List<Map<String, String>> toList() {
		List<Map<String, String>> grades = new ArrayList<>();
		for (Grade grade : Grade.values()) {
			Map<String, String> item = new HashMap<>();
			item.put("label", grade.getLabel());
			item.put("key", grade.name());
			grades.add(item);
		}

		return grades;
	}
}
