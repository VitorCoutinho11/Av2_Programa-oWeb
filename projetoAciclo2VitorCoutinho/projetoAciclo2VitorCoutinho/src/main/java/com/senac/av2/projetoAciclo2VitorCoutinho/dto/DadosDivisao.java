package com.senac.av2.projetoAciclo2VitorCoutinho.dto;

import java.io.Serializable;

public class DadosDivisao  implements Serializable {
    private static final long serialVersionUID = 1L;

    private double dividendo;
    private double divisor;

    // Construtor vazio necessário para desserialização JSON
    public DadosDivisao() {}

    public DadosDivisao(double dividendo, double divisor) {
        this.dividendo = dividendo;
        this.divisor = divisor;
    }

    // Getters e Setters
    public double getDividendo() { return dividendo; }
    public void setDividendo(double dividendo) { this.dividendo = dividendo; }
    public double getDivisor() { return divisor; }
    public void setDivisor(double divisor) { this.divisor = divisor; }
}
