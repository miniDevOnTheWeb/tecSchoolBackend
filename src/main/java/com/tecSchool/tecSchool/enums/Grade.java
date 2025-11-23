package com.tecSchool.tecSchool.enums;

import com.fasterxml.jackson.annotation.JsonValue;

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
}
