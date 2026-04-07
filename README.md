# 🚗 Buscador FIPE(Java CLI)

Aplicação de linha de comando desenvolvida em **Java 17** e **Spring Boot** para consulta de preços de veículos baseados em uma API pública da Tabela FIPE.

## 🎯 Objetivo do Projeto
Desenvolvido como projeto prático do curso **"Java: trabalhando com lambdas, streams e Spring Framework"** da Alura, este buscador tem como foco exercitar os conceitos de:
* Integração com APIs REST externas de forma resiliente.
* Manipulação e mapeamento de dados JSON utilizando a biblioteca **Jackson**.
* Criação de interfaces de usuário via terminal (CLI).
* Aplicação prática de **Expressões Lambda** e **Java Streams** para processamento de coleções.

## 🛠️ Tecnologias Utilizadas
* **Java 17** (Linguagem principal)
* **Spring Boot 3** (Gerenciamento de dependências e ciclo de vida)
* **Jackson** (Desserialização de JSON para Java Records)
* **Maven** (Automação de build)

## 🌐 Integração com API
O projeto consome a **API Fipe v2**, uma interface RESTful que fornece dados processados da Tabela Fipe.

* **Documentação Oficial:** [Fipe API v2](https://deividfortuna.github.io/fipe/v2/)
* **Endpoint Base:** `https://fipe.parallelum.com.br/api/v2/`
### Recursos (Endpoints) Utilizados:
A aplicação realiza requisições hierárquicas para obter os detalhes do veículo:
- **Marcas:** `GET /marcas`
- **Modelos:** `GET /marcas/{id}/modelos`
- **Anos:** `GET /marcas/{id}/modelos/{id}/anos`
- **Dados FIPE:** `GET /marcas/{id}/modelos/{id}/anos/{id}`

## 🏗️ Arquitetura e Decisões Técnicas
* **Inversão de Controle (IoC):** O Spring Boot gerencia o ciclo de vida da aplicação via `CommandLineRunner`.
* **Imutabilidade com Records:** Uso de `record` para DTOs (Data Transfer Objects), garantindo dados íntegros e código mais limpo.
* **Streams API:** Uso intensivo de Java Streams para filtragem e busca rápida dentro das coleções de dados.
* **Validação de Fluxo:** Implementação de um validador genérico de entradas que confronta o *input* do usuário com os dados já carregados em memória antes de disparar novas requisições.
  * **Benefício Técnico:** Utiliza a estratégia de *Fail-Fast*, evitando o consumo desnecessário da API com parâmetros inconsistentes e economizando banda e processamento.
  * **Resiliência:** Garante a integridade do fluxo e evita o encerramento abrupto (*crash*) da aplicação, solicitando a correção imediata de dados inválidos sem perder o estado atual da consulta.


##  Como Executar
Para rodar o projeto localmente, você precisará do Java JDK 17+ instalado.

1. Clone o repositório:
   ```bash
   git clone https://github.com/miguelamadio/buscador-fipe.git
2. Entre na pasta:
   ```bash
   cd buscador-fipe
3. Execute via Maven:
   ```bash
   ./mvnw spring-boot:run