package com.mateusesp.backend.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transacaos")
public class Transacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recebivel_id", nullable = false)
    private Recebivel recebivel;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal discountValue; // Deságio

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal netValue; // Valor líquido

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Moeda moedaPagamento;

    @Column(precision = 19, scale = 4)
    private BigDecimal appliedTaxaCambio;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransacaoStatus status;

    @Column(nullable = false)
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Transacao() {}

    public Transacao(Long id, Recebivel recebivel, BigDecimal discountValue, BigDecimal netValue, Moeda moedaPagamento, BigDecimal appliedTaxaCambio, TransacaoStatus status, LocalDateTime createdAt) {
        this.id = id;
        this.recebivel = recebivel;
        this.discountValue = discountValue;
        this.netValue = netValue;
        this.moedaPagamento = moedaPagamento;
        this.appliedTaxaCambio = appliedTaxaCambio;
        this.status = status;
        this.createdAt = createdAt;
    }

    public static TransacaoBuilder builder() {
        return new TransacaoBuilder();
    }

    public static class TransacaoBuilder {
        private Long id;
        private Recebivel recebivel;
        private BigDecimal discountValue;
        private BigDecimal netValue;
        private Moeda moedaPagamento;
        private BigDecimal appliedTaxaCambio;
        private TransacaoStatus status;
        private LocalDateTime createdAt;

        TransacaoBuilder() {}

        public TransacaoBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public TransacaoBuilder recebivel(Recebivel recebivel) {
            this.recebivel = recebivel;
            return this;
        }

        public TransacaoBuilder discountValue(BigDecimal discountValue) {
            this.discountValue = discountValue;
            return this;
        }

        public TransacaoBuilder netValue(BigDecimal netValue) {
            this.netValue = netValue;
            return this;
        }

        public TransacaoBuilder moedaPagamento(Moeda moedaPagamento) {
            this.moedaPagamento = moedaPagamento;
            return this;
        }

        public TransacaoBuilder appliedTaxaCambio(BigDecimal appliedTaxaCambio) {
            this.appliedTaxaCambio = appliedTaxaCambio;
            return this;
        }

        public TransacaoBuilder status(TransacaoStatus status) {
            this.status = status;
            return this;
        }

        public TransacaoBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Transacao build() {
            return new Transacao(id, recebivel, discountValue, netValue, moedaPagamento, appliedTaxaCambio, status, createdAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Recebivel getRecebivel() { return recebivel; }
    public void setRecebivel(Recebivel recebivel) { this.recebivel = recebivel; }

    public BigDecimal getDiscountValue() { return discountValue; }
    public void setDiscountValue(BigDecimal discountValue) { this.discountValue = discountValue; }

    public BigDecimal getNetValue() { return netValue; }
    public void setNetValue(BigDecimal netValue) { this.netValue = netValue; }

    public Moeda getMoedaPagamento() { return moedaPagamento; }
    public void setMoedaPagamento(Moeda moedaPagamento) { this.moedaPagamento = moedaPagamento; }

    public BigDecimal getAppliedTaxaCambio() { return appliedTaxaCambio; }
    public void setAppliedTaxaCambio(BigDecimal appliedTaxaCambio) { this.appliedTaxaCambio = appliedTaxaCambio; }

    public TransacaoStatus getStatus() { return status; }
    public void setStatus(TransacaoStatus status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
