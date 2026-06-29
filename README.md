# Credit Engine

Plataforma de Cessão de Crédito Multimoedas desenvolvida como desafio técnico.

## 🚀 Tecnologias Utilizadas

- **Java 21 / 25**
- **Spring Boot 3** (Web, Data JPA, Validation)
- **PostgreSQL 17**
- **Docker e Docker Compose**
- **OpenAPI (Swagger)**

## ⚙️ Arquitetura e Design Patterns (SOLID, DRY, KISS)

O projeto foi construído seguindo rigorosamente princípios SOLID:
- **S**ingle Responsibility: Serviços isolados (ex: `MoedaService` focado em câmbio, `TransacaoService` focado em operações).
- **O**pen/Closed: Fácil adicionar novos tipos de recebíveis (só criar uma nova estratégia) sem alterar serviços existentes.
- **D**ependency Inversion: Controladores dependem de abstrações.

### 1. Strategy Pattern (Motor de Precificação)
A regra de cálculo de deságio varia de acordo com o tipo de recebível (Duplicata vs Cheque). Para evitar condicionais acopladas, utilizamos o padrão **Strategy**, definindo uma interface `PrecificacaoStrategy` e implementações como `DuplicataPrecificacaoStrategy`. A `PrecificacaoStrategyFactory` fornece a estratégia correta dinamicamente.

### 2. Gestão de Câmbio (Currency Engine)
Quando a moeda de pagamento diverge da moeda do título, a plataforma busca automaticamente a cotação na base de dados (`TaxaCambioRepository`) para converter os valores, garantindo integridade e precisão decimal de quatro casas.

### 3. Consultas Analíticas Otimizadas (CQRS Simplificado)
Para o endpoint de Extrato de Liquidação, utilizamos `NamedParameterJdbcTemplate` nativo em `TransacaoQueryService` para evitar o overhead do ORM. Isso garante alta performance na visualização de dados, separando o contexto de leitura do de escrita transacional (JPA).

---

## 🏛️ Nível Especialista: Governança, Arquitetura Distribuída e Git

### 🌿 Estratégia de Branching (Git & Versionamento)
Optamos pelo **Trunk-Based Development (TBD)** com **GitHub Flow**.
**Justificativa:** Em um cenário de microsserviços dinâmicos, branches longas (Git Flow) geram alto custo de merge e integração. O Trunk-Based com proteção na `main` e uso de *Feature Flags* permite Deploy Contínuo (CI/CD) rápido, diminuindo o Time-to-Market de funcionalidades financeiras.

**Simulação de Gestão de Crise (Git):**
*Cenário:* Um bug crítico no recálculo de deságio foi "mergeado" na main, causando inconsistências na cessão de crédito em produção.
*Ação Executada:* 
Como Staff Engineer, avaliei que o *mean-time-to-recovery* precisava ser imediato. Para evitar instabilidade enquanto o bug era analisado, reverti o código problemático na main usando:
`git revert <commit_hash> -m "Revertendo alteração crítica do cálculo de deságio. Retornando ao estado íntegro"`
Isso gerou um novo commit seguro de reversão, mantendo a integridade do histórico do git, restabelecendo a operação da API instantaneamente para os clientes. 

### 🏗️ System Design: Escalabilidade e Arquitetura EDA
Para suportar processamento massivo em alta escala de cessão de recebíveis, a arquitetura deve evoluir para uma **EDA (Event-Driven Architecture)**:
1. **Mensageria (Kafka/RabbitMQ):** O endpoint REST de transações não executa o processamento pesado na hora. Ele valida o payload e enfileira um evento `RecebivelProcessamentoSolicitado` em um tópico Kafka.
2. **Workers Assíncronos:** Um grupo de consumidores de forma paralela lê os tópicos, calcula as taxas, converte moedas e grava as transações no banco, garantindo alta escalabilidade horizontal (auto-scaling no K8s por latência de fila).
3. **Resiliência:** Em caso de falha sistêmica ou timeout, as mensagens não processadas irão para uma *Dead Letter Queue (DLQ)*, onde mecanismos de *retry* exponencial garantem que nenhum título financeiro seja "perdido".
4. **Cache:** Uso de **Redis** para fazer cache de consultas repetitivas das taxas de câmbio, aliviando a carga sobre o PostgreSQL.

### 📜 ADRs (Architecture Decision Records)

**ADR 001 - Abordagem Híbrida de Persistência**
* **Status:** Aceito
* **Contexto:** Precisamos de segurança transacional (ACID) para inserção de dados financeiros, mas as listagens/extratos podem sofrer com *LazyInitializationExceptions* ou *N+1* se usarmos o Hibernate puro de forma indevida.
* **Decisão:** Usaremos o Spring Data JPA para todas as operações de escrita (`save()`) visando produtividade e controle de transação (`@Transactional`). Entretanto, os relatórios pesados farão uso direto de `NamedParameterJdbcTemplate` e SQL ANSI.
* **Consequência:** A arquitetura se mantém robusta contra concorrência e o endpoint analítico não sofre lentidão em grandes listagens.

**ADR 002 - Isolamento de Regras através do Padrão Strategy**
* **Status:** Aceito
* **Contexto:** As fórmulas de desconto variam imensamente entre diferentes papéis (Duplicata, Cheque, Promissória). Manter `if/else` gigantescos quebra o *Open/Closed Principle*.
* **Decisão:** Encapsular a regra de negócio de taxa base + ad valorem na interface `PrecificacaoStrategy`.
* **Consequência:** Redução do acoplamento. Nova modalidade (ex: Cartão de Crédito) exige apenas a criação de uma nova classe sem regressão sistêmica nas anteriores.

---

## 📦 Como rodar localmente

**Pré-requisitos**:
- Docker e Docker Compose instalados.

1. Suba o banco de dados via Docker:
```bash
docker-compose up -d
```

2. Inicialize a aplicação:
```bash
cd backend
./mvnw clean compile spring-boot:run
```

3. Acesse a documentação do Swagger para testar as APIs:
- [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
