package com.galileo.resultados.modelos;

public class ResultadoPregunta {

    private String pregunta;
    private Integer uno;
    private Integer dos;
    private Integer tres;
    private Integer cuatro;
    private Integer cinco;

    public ResultadoPregunta(String pregunta, Integer uno, Integer dos,
                             Integer tres, Integer cuatro, Integer cinco) {
        this.pregunta = pregunta;
        this.uno = uno;
        this.dos = dos;
        this.tres = tres;
        this.cuatro = cuatro;
        this.cinco = cinco;
    }

    public String getPregunta() {
        return pregunta;
    }

    public Integer getUno() {
        return uno;
    }

    public Integer getDos() {
        return dos;
    }

    public Integer getTres() {
        return tres;
    }

    public Integer getCuatro() {
        return cuatro;
    }

    public Integer getCinco() {
        return cinco;
    }
}
