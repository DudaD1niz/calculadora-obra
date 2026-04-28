package com.example.calculadora.dto;

import java.util.List;

public class ConcretoRequest {

    private List<ArestaRequest> arestas;
    private Double alturaViga;

    public List<ArestaRequest> getArestas() {
        return arestas;
    }

    public void setArestas(List<ArestaRequest> arestas) {
        this.arestas = arestas;
    }

    public Double getAlturaViga() {
        return alturaViga;
    }

    public void setAlturaViga(Double alturaViga) {
        this.alturaViga = alturaViga;
    }
}