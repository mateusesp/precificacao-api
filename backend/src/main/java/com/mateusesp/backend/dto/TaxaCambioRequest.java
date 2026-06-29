package com.mateusesp.backend.dto;

import com.mateusesp.backend.model.Moeda;

import java.math.BigDecimal;

public class TaxaCambioRequest {
    private Moeda moedaBase;
    private Moeda moedaDestino;
    private BigDecimal taxa;

    public TaxaCambioRequest() {}

    public Moeda getMoedaBase() {
        return moedaBase;
    }

    public void setMoedaBase(Moeda moedaBase) {
        this.moedaBase = moedaBase;
    }

    public Moeda getMoedaDestino() {
        return moedaDestino;
    }

    public void setMoedaDestino(Moeda moedaDestino) {
        this.moedaDestino = moedaDestino;
    }

    public BigDecimal getTaxa() {
        return taxa;
    }

    public void setTaxa(BigDecimal taxa) {
        this.taxa = taxa;
    }
}
