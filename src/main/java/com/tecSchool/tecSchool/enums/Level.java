package com.tecSchool.tecSchool.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum Level {
    PRIMER_CICLO("I"),
    SEGUNDO_CICLO("II"),
    TERCER_CICLO("III"),
    BACHILLERATO("BACHILLERATO");

    private final String label;

    Level(String level) {
        this.label = level;
    }

    @JsonValue
    public String getLabel() {
        return label;
    }
}
