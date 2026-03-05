# 📚 Library API

API REST para gerenciamento de livros e autores desenvolvida com **Spring Boot**.

O objetivo do projeto é aplicar boas práticas de desenvolvimento backend utilizando arquitetura em camadas, DTOs, mapeamento com MapStruct e tratamento global de exceções.

---

# 🚀 Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MapStruct
- Lombok
- Bean Validation
- PostgreSQL / H2
- Maven

---

# 📂 Arquitetura do projeto

O projeto segue uma arquitetura em camadas:


controller
┣ dto
┣ mappers
┣ common (exception handler)

model

repository

exceptions

config


### Controller
Responsável por expor os endpoints da API.

### DTO
Objetos utilizados para transferência de dados entre cliente e servidor.

### Mapper
Conversão entre **DTOs e entidades** utilizando **MapStruct**.

### Model
Entidades do domínio da aplicação.

### Repository
Interfaces responsáveis pela comunicação com o banco de dados usando **Spring Data JPA**.

### Exceptions
Exceções customizadas da aplicação.

### GlobalExceptionHandler
Classe responsável por tratar exceções e retornar respostas padronizadas.

---

# 📖 Funcionalidades

### 👤 Autor

- Cadastrar autor
- Buscar autor por ID
- Listar autores

### 📚 Livro

- Cadastrar livro
- Buscar livros com filtros
- Listar livros cadastrados

---

# 🔍 Busca com filtros

A busca de livros pode ser feita utilizando **Specifications do Spring Data JPA**, permitindo consultas dinâmicas com múltiplos critérios.

Exemplo:


GET /livros?titulo=Java&genero=CIENCIA


---

# ⚠️ Tratamento de erros

A aplicação possui um **Global Exception Handler** que padroniza os erros retornados pela API.

Exemplo de resposta:


{
"status": 400,
"mensagem": "Erro de validação",
"erros": [
{
"campo": "titulo",
"erro": "não pode ser vazio"
}
]
}


---

# ▶️ Como executar o projeto

### 1️⃣ Clonar o repositório


git clone https://github.com/NathaRosa/libraryapi.git


### 2️⃣ Entrar no diretório


cd libraryapi


### 3️⃣ Rodar a aplicação


mvn spring-boot:run


A aplicação irá iniciar em:


http://localhost:8080


---

# 🎯 Objetivo do projeto

Este projeto foi desenvolvido com o objetivo de **aprofundar conhecimentos em desenvolvimento backend com Java e Spring Boot**, aplicando boas práticas como:

- Separação de responsabilidades
- Mapeamento entre camadas
- Tratamento centralizado de exceções
- Validação de dados
- Queries dinâmicas com Specifications

---

# 👨‍💻 Autor

**Nathã Rogério Rosa**

Desenvolvedor focado em Java e backend.

GitHub:  
https://github.com/NathaRosa
