# SaaS de Orçamentos para Autônomos

## Descrição

Este projeto é um SaaS de geração e gerenciamento de orçamentos para profissionais autônomos.

A aplicação permite:

* cadastro e autenticação de usuários
* login com JWT
* criação de orçamentos
* edição e remoção de orçamentos
* compartilhamento de orçamento por UUID
* visualização pública de orçamento

O projeto foi desenvolvido como estudo prático de backend utilizando Java + Spring Boot, com foco em APIs REST, autenticação e integração com banco de dados.

---

# Tecnologias Utilizadas

## Backend

* Java 21
* Spring Boot
* Spring Security
* JWT (JSON Web Token)
* Spring Data JPA
* Hibernate
* PostgreSQL
* Maven
* BCrypt

---

# Funcionalidades

## Autenticação

* Cadastro de usuário
* Login de usuário
* Geração de token JWT
* Rotas protegidas

## Orçamentos

* Criar orçamento
* Listar orçamentos
* Buscar orçamento por ID
* Atualizar orçamento
* Deletar orçamento
* Compartilhar orçamento via UUID

---

# Estrutura do Projeto

```text
src/main/java/com/orcamento/orcamento
│
├── Controller
├── config
├── dto
├── model
├── repository
├── security
├── service
└── util
```

---

# Como Executar o Projeto

## Pré-requisitos

Antes de iniciar, você precisa ter instalado:

* Java 21
* Maven
* PostgreSQL
* Git

---

## 1. Clone o repositório

```bash
git clone https://github.com/Felicissimo777/Saas_Orcamento-api.git
```

---

## 2. Acesse a pasta do projeto

```bash
cd Saas_Orcamento-api
```

---

## 3. Configure o banco de dados

Crie um banco PostgreSQL.

Depois configure o arquivo:

```properties
src/main/resources/application.properties
```

Exemplo:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/orcamento
spring.datasource.username=postgres
spring.datasource.password=sua_senha
```

---

## 4. Execute o projeto

### Pelo Maven

```bash
mvn spring-boot:run
```

### Ou pelo wrapper do Maven

Linux/Mac:

```bash
./mvnw spring-boot:run
```

Windows:

```bash
mvnw.cmd spring-boot:run
```

---

# Endpoints Principais

## Autenticação

### Registrar usuário

```http
POST /auth/register
```

### Login

```http
POST /auth/login
```

---

## Orçamentos

### Criar orçamento

```http
POST /orcamentos
```

### Listar orçamentos

```http
GET /orcamentos
```

### Buscar orçamento por ID

```http
GET /orcamentos/{id}
```

### Atualizar orçamento

```http
PUT /orcamentos/{id}
```

### Deletar orçamento

```http
DELETE /orcamentos/{id}
```

### Visualização pública

```http
GET /o/{uuid}
```

---

# Melhorias Futuras

* Relacionamento entre usuário e orçamento
* Deploy da aplicação
* Frontend integrado
* Dashboard financeiro
* Geração de PDF
* Envio de orçamento por email
* Controle de permissões
* Validações avançadas

---

# Objetivo do Projeto

O principal objetivo deste projeto foi praticar:

* construção de APIs REST
* autenticação JWT
* Spring Security
* integração com PostgreSQL
* arquitetura backend
* desenvolvimento de sistemas SaaS

Além disso, o projeto também serviu como experiência prática de desenvolvimento utilizando IA como apoio durante a construção da aplicação.

---

# Autor

Desenvolvido por Guilherme Miranda Silva Felicissimo.
