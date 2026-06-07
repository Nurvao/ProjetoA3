# Projeto A3 - verificador de links

## Sobre o Projeto

O Projeto A3 é uma aplicação desenvolvida em Java com Spring Boot que realiza a análise de links para identificar possíveis tentativas de phishing, golpes ou URLs suspeitas.

O sistema utiliza regras de validação e integração com Inteligência Artificial através do Ollama e LangChain4j para gerar análises mais detalhadas sobre os links enviados pelos usuários.

Além disso, os resultados das análises são armazenados em banco de dados PostgreSQL, evitando consultas repetidas e melhorando o desempenho da aplicação.

---

## Objetivo

Desenvolver uma solução capaz de:

- Identificar URLs potencialmente maliciosas.
- Classificar o nível de risco do link.
- Gerar uma análise utilizando IA.
- Armazenar resultados para consultas futuras.
- Auxiliar usuários na prevenção de ataques de phishing.

---

## Funcionalidades

### Validação de Links

O sistema analisa URLs recebidas e verifica padrões suspeitos como:

- Uso de HTTP ao invés de HTTPS;
- Serviços de encurtamento de links (bit.ly);
- Presença de palavras associadas a golpes:
  - login
  - free
  - ganhe

### Análise por Inteligência Artificial

A aplicação utiliza:

- Ollama
- LangChain4j

para gerar uma explicação sobre o possível risco da URL.

### Persistência de Dados

As análises realizadas são armazenadas no PostgreSQL.

Quando um link já foi analisado anteriormente, o sistema retorna os dados diretamente do banco de dados, evitando nova consulta à IA.

---

## Tecnologias Utilizadas

### Backend

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- Maven

### Inteligência Artificial

- Ollama
- LangChain4j

### Banco de Dados

- PostgreSQL

### Ferramentas

- Git
- GitHub
- Eclipse / IntelliJ IDEA

---

## Estrutura do Projeto

```bash
src/
│
├── controller/
│   └── AccountController.java
│
├── service/
│   └── AccountService.java
│
├── repositories/
│   └── AccountRepository.java
│
├── entity/
│   └── account/
│       └── Account.java
│
├── ia/
│   └── ollama/
│       ├── controller/
│       └── service/
│
└── config/
    └── CorsConfig.java
```

---

##  Pré-requisitos

Antes de executar o projeto, instale:

- Java 17+
- Maven
- PostgreSQL
- Ollama

---

##  Como Executar

### 1. Clonar o Repositório

```bash
git clone https://github.com/Nurvao/ProjetoA3.git
```

### 2. Entrar na Pasta

```bash
cd ProjetoA3
```

### 3. Configurar o Banco de Dados

Crie um banco PostgreSQL e ajuste o arquivo:

```properties
application.properties
```

Exemplo:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/projeto_a3
spring.datasource.username=postgres
spring.datasource.password=senha

spring.jpa.hibernate.ddl-auto=update
```

### 4. Iniciar o Ollama

Exemplo:

```bash
ollama serve
```

Baixar um modelo:

```bash
ollama pull llama3
```

### 5. Executar a Aplicação

```bash
mvn spring-boot:run
```

ou

```bash
./mvnw spring-boot:run
```

---

##  Endpoints

### Validar Link

**POST**

```http
POST /link/validar
```

### Body

```json
{
  "url": "http://site-suspeito.com"
}
```

### Resposta

```json
{
  "url": "http://site-suspeito.com",
  "status": "ALTO",
  "risco": 85,
  "analiseIA": "O link apresenta características comuns de phishing.",
  "origem": "IA"
}
```

---

### Chat com IA

**GET**

```http
GET /chat?mensagem=Olá
```

### Exemplo de Resposta

```json
"Olá! Como posso ajudar?"
```

---

## Banco de Dados

Tabela principal:

```sql
tb_links
```

---

## Equipe

Projeto desenvolvido para a atividade A3 da graduação.

Integrantes:

- Enzo Gross Almeida Mota
- Felipe Cezar Ramos Firmino

---

## 📄 Licença

Projeto acadêmico desenvolvido para fins educacionais.
