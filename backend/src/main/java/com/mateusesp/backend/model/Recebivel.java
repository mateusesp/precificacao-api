package com.mateusesp.backend.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "recebivels")
public class Recebivel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String nomeCedente;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal valorBruto;

    @Column(nullable = false)
    private LocalDate dataVencimento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RecebivelTipo tipo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Moeda moeda;

    public Recebivel() {}

    public Recebivel(Long id, String nomeCedente, BigDecimal valorBruto, LocalDate dataVencimento, RecebivelTipo tipo, Moeda moeda) {
        this.id = id;
        this.nomeCedente = nomeCedente;
        this.valorBruto = valorBruto;
        this.dataVencimento = dataVencimento;
        this.tipo = tipo;
        this.moeda = moeda;
    }

    public static RecebivelBuilder builder() {
        return new RecebivelBuilder();
    }

    public static class RecebivelBuilder {
        private Long id;
        private String nomeCedente;
        private BigDecimal valorBruto;
        private LocalDate dataVencimento;
        private RecebivelTipo tipo;
        private Moeda moeda;

        RecebivelBuilder() {}

        public RecebivelBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public RecebivelBuilder nomeCedente(String nomeCedente) {
            this.nomeCedente = nomeCedente;
            return this;
        }

        public RecebivelBuilder valorBruto(BigDecimal valorBruto) {
            this.valorBruto = valorBruto;
            return this;
        }

        public RecebivelBuilder dataVencimento(LocalDate dataVencimento) {
            this.dataVencimento = dataVencimento;
            return this;
        }

        public RecebivelBuilder tipo(RecebivelTipo tipo) {
            this.tipo = tipo;
            return this;
        }

        public RecebivelBuilder moeda(Moeda moeda) {
            this.moeda = moeda;
            return this;
        }

        public Recebivel build() {
            return new Recebivel(id, nomeCedente, valorBruto, dataVencimento, tipo, moeda);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomeCedente() { return nomeCedente; }
    public void setNomeCedente(String nomeCedente) { this.nomeCedente = nomeCedente; }

    public BigDecimal getValorBruto() { return valorBruto; }
    public void setValorBruto(BigDecimal valorBruto) { this.valorBruto = valorBruto; }

    public LocalDate getDataVencimento() { return dataVencimento; }
    public void setDataVencimento(LocalDate dataVencimento) { this.dataVencimento = dataVencimento; }

    public RecebivelTipo getTipo() { return tipo; }
    public void setTipo(RecebivelTipo tipo) { this.tipo = tipo; }

    public Moeda getMoeda() { return moeda; }
    public void setMoeda(Moeda moeda) { this.moeda = moeda; }
}
