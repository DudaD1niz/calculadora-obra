package com.example.calculadora.dto;

import java.util.List;

public class TijoloRequest {

    private List<ArestaRequest> arestas;
    private Double alturaTijolo;
    private Double larguraTijolo;
    private Double percentualPerda;

    public List<ArestaRequest> getArestas() { return arestas; }
    public void setArestas(List<ArestaRequest> arestas) { this.arestas = arestas; }

    public Double getAlturaTijolo() { return alturaTijolo; }
    public void setAlturaTijolo(Double alturaTijolo) { this.alturaTijolo = alturaTijolo; }

    public Double getLarguraTijolo() { return larguraTijolo; }
    public void setLarguraTijolo(Double larguraTijolo) { this.larguraTijolo = larguraTijolo; }

    public Double getPercentualPerda() { return percentualPerda; }
    public void setPercentualPerda(Double percentualPerda) { this.percentualPerda = percentualPerda; }
}