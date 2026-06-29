package com.mateusesp.backend.dto;

import com.mateusesp.backend.model.Moeda;
import com.mateusesp.backend.model.TransacaoStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransacaoResumoDTO {
    private Long transacaoId;
    private String nomeCedente;
    private BigDecimal valorBruto;
    private BigDecimal discountValue;
    private BigDecimal netValue;
    private Moeda moedaPagamento;
    private TransacaoStatus status;
    private LocalDateTime createdAt;

    public TransacaoResumoDTO() {}

    public TransacaoResumoDTO(Long transacaoId, String nomeCedente, BigDecimal valorBruto, BigDecimal discountValue, BigDecimal netValue, Moeda moedaPagamento, TransacaoStatus status, LocalDateTime createdAt) {
        this.transacaoId = transacaoId;
        this.nomeCedente = nomeCedente;
        this.valorBruto = valorBruto;
        this.discountValue = discountValue;
        this.netValue = netValue;
        this.moedaPagamento = moedaPagamento;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getTransacaoId() {
        return transacaoId;
    }

    public void setTransacaoId(Long transacaoId) {
        this.transacaoId = transacaoId;
    }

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

    public BigDecimal getDiscountValue() {
        return discountValue;
    }

    public void setDiscountValue(BigDecimal discountValue) {
        this.discountValue = discountValue;
    }

    public BigDecimal getNetValue() {
        return netValue;
    }

    public void setNetValue(BigDecimal netValue) {
        this.netValue = netValue;
    }

    public Moeda getMoedaPagamento() {
        return moedaPagamento;
    }

    public void setMoedaPagamento(Moeda moedaPagamento) {
        this.moedaPagamento = moedaPagamento;
    }

    public TransacaoStatus getStatus() {
        return status;
    }

    public void setStatus(TransacaoStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
