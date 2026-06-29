package com.mateusesp.backend.dto;

import com.mateusesp.backend.model.Moeda;
import com.mateusesp.backend.model.RecebivelTipo;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ProcessarRecebivelRequest {
    private String nomeCedente;
    private BigDecimal valorBruto;
    private LocalDate dataVencimento;
    private RecebivelTipo tipo;
    private Moeda moedaBase;
    private Moeda moedaPagamento;
    private BigDecimal taxaBase;

    public ProcessarRecebivelRequest() {}

    public String getNomeCedente() {
        return nomeCedente;
    }

    public void setNomeCedente(String nomeCedente) {
        this.nomeCedente = nomeCedente;
    }

    public BigDecimal getValorBruto() {
        return valorBruto;
    }

    public void setValorBruto(BigDecimal valorBruto) {
        this.valorBruto = valorBruto;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public RecebivelTipo getTipo() {
        return tipo;
    }

    public void setTipo(RecebivelTipo tipo) {
        this.tipo = tipo;
    }

    public Moeda getMoedaBase() {
        return moedaBase;
    }

    public void setMoedaBase(Moeda moedaBase) {
        this.moedaBase = moedaBase;
    }

    public Moeda getMoedaPagamento() {
        return moedaPagamento;
    }

    public void setMoedaPagamento(Moeda moedaPagamento) {
        this.moedaPagamento = moedaPagamento;
    }

    public BigDecimal getTaxaBase() {
        return taxaBase;
    }

    public void setTaxaBase(BigDecimal taxaBase) {
        this.taxaBase = taxaBase;
    }
}
