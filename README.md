# 🎵 Gravadora API — Catálogo Musical

API RESTful desenvolvida em **Java 21** e **Spring Boot** para gerenciamento de um catálogo de músicas, artistas e estilos musicais, acompanhada de uma interface web integrada em HTML/CSS/JavaScript para testes e operação visual do CRUD.

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![HTML5](https://img.shields.io/badge/HTML5-Interface_Web-E34F26?style=for-the-badge&logo=html5&logoColor=white)

---

## 📋 Sobre o Projeto

O sistema simula a base de dados de uma gravadora, permitindo cadastrar, listar, atualizar e excluir (**CRUD completo**) **Artistas**, **Estilos Musicais** e **Músicas**, respeitando os relacionamentos entre entidades (`@ManyToOne`) e boas práticas de isolamento de camadas com **DTOs (`record`)** e **Bean Validation**.

### ✨ Funcionalidades
* **Gerenciamento de Artistas:** Cadastro, edição, listagem e exclusão com nome e nacionalidade.
* **Gerenciamento de Estilos Musicais:** Cadastro, edição, listagem e exclusão de gêneros musicais únicos.
* **Gerenciamento de Músicas:** Vínculo relacional entre título, duração (em segundos), artista e estilo musical.
* **Painel Web Integrado:** Página estática servida diretamente pelo Spring Boot (`http://localhost:8080/`) para operar todo o CRUD sem depender exclusivamente de clientes HTTP externos.

---

## 🏗️ Arquitetura do Projeto

O código segue o padrão arquitetural em camadas:

```text
src/main/
├── java/com/julia/gravadora/
│   ├── controller/   # Endpoints REST (@RestController) e respostas HTTP
│   ├── service/      # Regras de negócio, validações e conversões Entity <-> DTO
│   ├── repository/   # Interfaces Spring Data JPA para acesso ao MySQL
│   ├── dto/          # Java Records para contratos de entrada (Request) e saída (Response)
│   └── model/        # Entidades JPA (@Entity) e mapeamento relacional
└── resources/
    ├── static/
    │   └── index.html              # Interface web integrada (CRUD visual)
    └── application.properties      # Configurações de banco e JPA
```

    ---

## 👩‍💻 Autora

Desenvolvido por **Júlia Faria Buzo** — Formada em Análise e Desenvolvimento de Sistemas.

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/juliafariabuzo/)
[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/JuliaFariaBuzo)
