# AI Usage

Este documento relata o uso de Inteligência Artificial durante a resolução do desafio técnico.

## 🛠️ Prompts Estratégicos Utilizados

A IA foi utilizada principalmente como Copilot de codificação e geração de boilerplate:

1. **Geração da Modelagem de Dados e JPA**: 
   - *Uso*: Geração de classes Java (`@Entity`, `@Table`) a partir da leitura dos requisitos de negócio (Ex: `Receivable`, `Transaction`, `ExchangeRate`).
   - *Impacto*: Economizou considerável tempo de setup de atributos, anotações de banco e Getters/Setters.

2. **Criação do Strategy Pattern**:
   - *Uso*: Estruturação inicial do padrão.
   - *Impacto*: A IA construiu rapidamente as duas estratégias (`Duplicata` e `Cheque`), bem como a abstração e injeção do Factory.

3. **Geração de Query Otimizada**:
   - *Uso*: Estruturação de um endpoint otimizado usando `NamedParameterJdbcTemplate`.
   - *Impacto*: Acelerou a construção dinâmica de `StringBuilder` para uma rota flexível.

## ⚠️ Análise Crítica e Correções

- **Onde a IA economizou tempo?**
  Na montagem do projeto base, setup do `pom.xml` (dependências), documentação (Swagger, README) e elaboração rápida de testes unitários baseados no comportamento dos algoritmos.
  
- **Onde a IA se equivocou e precisou de ajuste?**
  Na primeira iteração do setup da aplicação, havia uma divergência entre as versões do Java no ambiente (que tinha outra versão padrão instalada) e o código gerado. Quando os testes foram rodar localmente, notamos que o Maven usava a versão antiga. Sob demanda, fui instruído a garantir que o `pom.xml` utilizasse o Java 25 `<java.version>25</java.version>` para usar a versão mais recente solicitada.

- **Conclusão**
  O uso de IA aumentou exponencialmente a produtividade, atuando sob demanda para scaffolding e documentação, permitindo focar 100% da inteligência analítica na garantia da robustez do Strategy Pattern, da conversão cambial e nas regras transacionais.
