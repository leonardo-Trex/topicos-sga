package br.unitins.topicos1.sga.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;

@JsonFormat(shape = Shape.OBJECT)
public enum Regiao {
    CENTRO_OESTE(1l, "Centrro-Oeste"),
    NORDESTE(2l, "Nordeste"),
    NORTE(3l, "Norte"),
    SUDESTE(4l, "Sudeste"),
    SUL(5l, "Sul");

    private final Long ID;
    private final String NOME;

    private Regiao(Long id, String nome) {
        this.ID = id;
        this.NOME = nome;
    }

    public Long getID() {
        return ID;
    }

    public String getNOME() {
        return NOME;
    }

    public static Regiao valueOf(Long id) {
     
        if (id == null)
            return null;
        
        for (Regiao r : values()) {
            if (r.getID() == id)
                return r;
        }

        return null;
    }
}
