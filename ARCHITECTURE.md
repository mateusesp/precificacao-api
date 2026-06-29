# Documentação de Arquitetura e Classes (Backend)

Este documento descreve detalhadamente a estrutura de pacotes e as responsabilidades de cada classe implementada no backend do **SRM Credit Engine**, organizadas seguindo os princípios de *Clean Architecture* e *SOLID*.

---

## 1. Pacote `controller`
Responsável por expor as APIs REST e lidar com o roteamento HTTP, delegando a lógica de negócio para a camada de serviço.

* **`CurrencyController.java`**: Expõe endpoints relacionados a moedas. Permite o cadastro e atualização de taxas de câmbio (Ex: Dólar para Real).
* **`TransactionController.java`**: Ponto central de entrada para as operações de crédito. Expõe o endpoint de processamento de recebíveis (Duplicatas, Cheques) e o endpoint para extração de relatórios analíticos de transações.

---

## 2. Pacote `service`
Contém as regras de negócio centrais da aplicação, regras de transação e orquestração dos repositórios.

* **`CurrencyService.java`**: Gerencia a lógica de cadastro de taxas de câmbio e provê métodos para buscar a cotação válida entre moedas.
* **`TransactionService.java`**: Orquestra o núcleo do motor de crédito. Recebe requisições de processamento, identifica o tipo de recebível, delega o cálculo de descontos/juros para a *Pricing Strategy* adequada, converte os valores cambiais e persiste as transações.
* **`TransactionQueryService.java`**: Serviço focado exclusivamento na **leitura e geração de relatórios**. Utiliza `NamedParameterJdbcTemplate` para executar consultas otimizadas e dinâmicas direto no banco, ideal para extrações volumosas.

### Sub-pacote `service.strategy`
Implementa o padrão de projeto *Strategy* e *Factory* para isolar as diferentes regras de cálculo de juros/descontos.

* **`PricingStrategy.java`**: Interface base que define o contrato de cálculo de preço/desconto.
* **`PricingStrategyFactory.java`**: *Factory* que recebe o tipo do recebível e devolve, em tempo de execução, a estratégia correta (evitando longos blocos de `if/else` no código principal).
* **`DuplicataPricingStrategy.java`**: Implementa a regra específica de cálculo de desconto para **Duplicatas** (ex: juros simples baseados em dias).
* **`ChequePricingStrategy.java`**: Implementa a regra específica de cálculo de desconto para **Cheques**.

---

## 3. Pacote `model` (Entidades / Domínio)
Mapeamento Objeto-Relacional (JPA) que reflete as tabelas do banco de dados e contém o modelo rico de domínio.

* **`Receivable.java`**: Entidade principal que representa um título de crédito (valor de face, vencimento, cedente, tipo).
* **`Transaction.java`**: Representa uma transação de desconto já efetivada. Possui os dados financeiros finais após cálculo e conversão.
* **`ExchangeRate.java`**: Representa a taxa de câmbio entre duas moedas no sistema.
* **`Currency.java`**: Enumeração com as moedas suportadas pelo sistema (Ex: USD, BRL, EUR).
* **`ReceivableType.java`**: Enumeração definindo os tipos de recebíveis suportados (DUPLICATA, CHEQUE).
* **`TransactionStatus.java`**: Enumeração com o estado da transação (Ex: PROCESSING, APPROVED, ERROR).

---

## 4. Pacote `dto` (Data Transfer Objects)
Classes usadas unicamente para trafegar dados entre o Cliente e a API, evitando o vazamento das entidades JPA.

* **`ProcessReceivableRequest.java`**: Payload recebido no ato do processamento de um recebível.
* **`ExchangeRateRequest.java`**: Payload recebido para inserir ou atualizar uma taxa de câmbio.
* **`TransactionSummaryDTO.java`**: Objeto achatado (flat) retornado pela query JDBC otimizada na extração do relatório.

---

## 5. Pacote `repository`
Camada de acesso a dados (Data Access) orquestrada pelo Spring Data JPA.

* **`ReceivableRepository.java`**: Realiza persistência e consultas básicas de recebíveis.
* **`TransactionRepository.java`**: Persistência de transações geradas.
* **`ExchangeRateRepository.java`**: Busca as taxas de câmbio cadastradas.

---

## 6. Pacote `exception`
Gerenciamento centralizado de erros para que a API retorne mensagens e status HTTP padronizados.

* **`GlobalExceptionHandler.java`**: Intercepta exceções lançadas por toda a aplicação usando `@ControllerAdvice`.
* **`ErrorResponse.java`**: Modelo padrão do JSON retornado aos clientes da API quando ocorre algum erro.

---

## 7. Raiz do pacote
* **`BackendApplication.java`**: Classe principal (EntryPoint) que inicializa o contexto do Spring Boot.
