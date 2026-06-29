# Modelagem de Dados e Scripts DDL

## 1. Diagrama ER

```mermaid
erDiagram
    RECEBIVEIS ||--o{ TRANSACOES : gera
    RECEBIVEIS {
        Long id PK
        String nome_cedente
        BigDecimal valor_bruto
        LocalDate data_vencimento
        String tipo "DUPLICATA, CHEQUE"
        String moeda "BRL, USD"
    }
    TRANSACOES {
        Long id PK
        Long recebivel_id FK
        BigDecimal valor_desconto
        BigDecimal valor_liquido
        String moeda_pagamento "BRL, USD"
        BigDecimal taxa_cambio_aplicada
        String status "PENDENTE, CONCLUIDO, FALHA"
        LocalDateTime criado_em
    }
    TAXAS_CAMBIO {
        Long id PK
        String moeda_base
        String moeda_destino
        BigDecimal taxa
        LocalDateTime data_efetiva
    }
```

## 2. Scripts DDL (PostgreSQL)

```sql
CREATE TABLE taxas_cambio (
    id BIGSERIAL PRIMARY KEY,
    moeda_base VARCHAR(3) NOT NULL,
    moeda_destino VARCHAR(3) NOT NULL,
    taxa NUMERIC(19, 4) NOT NULL,
    data_efetiva TIMESTAMP NOT NULL
);

CREATE TABLE recebiveis (
    id BIGSERIAL PRIMARY KEY,
    nome_cedente VARCHAR(255) NOT NULL,
    valor_bruto NUMERIC(19, 4) NOT NULL,
    data_vencimento DATE NOT NULL,
    tipo VARCHAR(50) NOT NULL,
    moeda VARCHAR(3) NOT NULL
);

CREATE TABLE transacoes (
    id BIGSERIAL PRIMARY KEY,
    recebivel_id BIGINT NOT NULL,
    valor_desconto NUMERIC(19, 4) NOT NULL,
    valor_liquido NUMERIC(19, 4) NOT NULL,
    moeda_pagamento VARCHAR(3) NOT NULL,
    taxa_cambio_aplicada NUMERIC(19, 4),
    status VARCHAR(50) NOT NULL,
    criado_em TIMESTAMP NOT NULL,
    CONSTRAINT fk_recebivel FOREIGN KEY (recebivel_id) REFERENCES recebiveis(id)
);
```
