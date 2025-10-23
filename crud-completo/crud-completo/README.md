# 🧑‍💻 CRUD Completo com Spring Boot

Este projeto é um **CRUD completo de Usuários**, desenvolvido com **Spring Boot** como parte do meu aprendizado inicial na linguagem **Java**.  
O objetivo foi colocar em prática os principais conceitos do framework e aprender a estruturar uma aplicação de forma profissional.

---

## 🚀 Tecnologias utilizadas

- **Java 17**
- **Spring Boot 3**
    - Spring Web
    - Spring Data JPA
    - Spring Validation
- **Banco de dados H2 (em memória)** – versão inicial
- **PostgreSQL** – próxima etapa de evolução do projeto
- **Lombok**
- **Maven**
- **IntelliJ IDEA**

---

## 📂 Estrutura do Projeto

src/
└── main/
├── java/
│ └── com.kauacostadev.crud_completo/
│ ├── controller/ # Endpoints REST
│ ├── business/ # Regras de negócio (Service)
│ ├── infrastructure/
│ │ ├── entitys/ # Entidades JPA
│ │ ├── repositorys/ # Interfaces de repositório
│ │ └── exception/ # Tratamento global de erros
│ └── CrudCompletoApplication.java
└── resources/
├── application.properties

🌐 Endpoints REST

| Método   | Endpoint     | Descrição                  | Corpo (JSON)                                                        |
| -------- | ------------ | -------------------------- | ------------------------------------------------------------------- |
| `POST`   | `/user`      | Cadastra um novo usuário   | `{ "nome": "Kauã", "email": "kaua@gmail.com", "pass": "123" }`      |
| `GET`    | `/user?id=1` | Busca usuário por ID       | -                                                                   |
| `PUT`    | `/user?id=1` | Atualiza usuário existente | `{ "nome": "Novo Nome", "email": "novo@email.com", "pass": "456" }` |
| `DELETE` | `/user?id=1` | Deleta usuário por ID      | -                                                                   |


🧠 O que aprendi

Criar e estruturar um projeto com Spring Boot

Configurar um banco de dados H2 e entender suas vantagens

Trabalhar com Spring Data JPA

Criar camadas separadas (Controller, Service, Repository)

Implementar um tratamento global de exceções

Usar Lombok para reduzir código repetitivo

Testar endpoints com Postman