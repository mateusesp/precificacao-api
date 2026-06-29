package com.mateusesp.backend.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "exchange_taxas")
public class TaxaCambio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Moeda moedaBase;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Moeda moedaDestino;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal taxa;

    @Column(nullable = false)
    private LocalDateTime effectiveDate;

    public TaxaCambio() {}

    public TaxaCambio(Long id, Moeda moedaBase, Moeda moedaDestino, BigDecimal taxa, LocalDateTime effectiveDate) {
        this.id = id;
        this.moedaBase = moedaBase;
        this.moedaDestino = moedaDestino;
        this.taxa = taxa;
        this.effectiveDate = effectiveDate;
    }

    public static TaxaCambioBuilder builder() {
        return new TaxaCambioBuilder();
    }

    public static class TaxaCambioBuilder {
        private Long id;
        private Moeda moedaBase;
        private Moeda moedaDestino;
        private BigDecimal taxa;
        private LocalDateTime effectiveDate;

        TaxaCambioBuilder() {}

        public TaxaCambioBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public TaxaCambioBuilder moedaBase(Moeda moedaBase) {
            this.moedaBase = moedaBase;
            return this;
        }

        public TaxaCambioBuilder moedaDestino(Moeda moedaDestino) {
            this.moedaDestino = moedaDestino;
            return this;
        }

        public TaxaCambioBuilder taxa(BigDecimal taxa) {
            this.taxa = taxa;
            return this;
        }

        public TaxaCambioBuilder effectiveDate(LocalDateTime effectiveDate) {
            this.effectiveDate = effectiveDate;
            return this;
        }

        public TaxaCambio build() {
            return new TaxaCambio(id, moedaBase, moedaDestino, taxa, effectiveDate);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Moeda getMoedaBase() { return moedaBase; }
    public void setMoedaBase(Moeda moedaBase) { this.moedaBase = moedaBase; }

    public Moeda getMoedaDestino() { return moedaDestino; }
    public void setMoedaDestino(Moeda moedaDestino) { this.moedaDestino = moedaDestino; }

    public BigDecimal getTaxa() { return taxa; }
    public void setTaxa(BigDecimal taxa) { this.taxa = taxa; }

    public LocalDateTime getEffectiveDate() { return effectiveDate; }
    public void setEffectiveDate(LocalDateTime effectiveDate) { this.effectiveDate = effectiveDate; }
}
