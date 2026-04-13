# AT1 T1 - KMP + Ktor: Sistema Financeiro API

## 📌 Sobre o Projeto
Este projeto é uma API Backend desenvolvida utilizando **Kotlin Multiplatform (KMP)** e o framework **Ktor**. O tema escolhido foi um **Sistema Financeiro**, contemplando o gerenciamento de Categorias de finanças (`Categories`) e Transações (`Transactions`).

O projeto atende a todos os requisitos solicitados na AT1 T1, incluindo uso de banco de dados conteinerizado, migrations, variáveis de ambiente e documentação via Swagger.

## 🛠️ Tecnologias e Ferramentas Utilizadas
* **Kotlin Multiplatform (KMP):** Módulo `shared` contendo Models e interfaces dos Repositories.
* **Ktor:** Framework para construção do servidor e rotas (Módulo `server`).
* **Gradle JVM:** Configurado para utilizar **jbr-21** (JetBrains Runtime 21).
* **PostgreSQL:** Banco de dados relacional.
* **Exposed:** Framework ORM (Object-Relational Mapping) nativo do Kotlin.
* **Docker & Docker Compose:** Subida do serviço de banco de dados.
* **Flyway:** Gerenciamento de Migrations e Seed Data.
* **Swagger/OpenAPI:** Documentação interativa dos endpoints.

---

## ⚙️ Estrutura de Rotas
A API possui 2 arquivos de rotas distintos, cada um com as 4 operações básicas (CRUD):
1. **`/categories`** (GET, POST, PUT, DELETE)
2. **`/transactions`** (GET, POST, PUT, DELETE)

---

## 🚀 Como rodar o projeto localmente

### 1. Pré-requisitos
Antes de começar, você precisará ter instalado em sua máquina:
* [Docker](https://www.docker.com/) e Docker Compose.
* [JDK 21](https://adoptium.net/) (Configurado na IDE preferencialmente como `jbr-21`).
* Uma IDE compatível, como o [IntelliJ IDEA](https://www.jetbrains.com/idea/).

### 2. Configurando as Variáveis de Ambiente
Na raiz do projeto, existe um arquivo chamado `.env.example`. 
1. Crie uma cópia desse arquivo ou renomeie-o para `.env`.
2. As credenciais padrão para o ambiente de desenvolvimento já estão preenchidas e prontas para uso.

### 3. Subindo o Banco de Dados (Docker)
O banco de dados do projeto roda via container. Para iniciá-lo, abra o terminal na raiz do projeto e execute:
```bash
docker-compose up -d
``` 
> **Nota:** Ao iniciar o servidor Ktor no próximo passo, o **Flyway** rodará automaticamente as migrations (`V1__Initial_Schema` e `V2__Seed_Data`), criando as tabelas e inserindo os dados iniciais.

### 4\. Executando o Servidor Ktor

Com o banco de dados rodando, inicie a aplicação através da task do Gradle:

```bash
./gradlew :server:run
```

*(Ou execute a classe `ApplicationKt` diretamente pela sua IDE).*

A aplicação estará disponível em: `localhost:8080`.

-----

## 📖 Documentação da API (Swagger)

Para testar os endpoints e visualizar o payload de cada requisição, acesse o Swagger com a aplicação rodando:

👉 **[http://localhost:8080/swagger](https://www.google.com/search?q=http://localhost:8080/swagger)**

-----

## 📂 Organização do Repositório (Resumo)

  * `composeApp/` - Aplicação Multiplataforma (Client).
  * `shared/` - Modelos (`Category`, `Transaction`) e Interfaces de Repository compartilhados.
  * `server/` - Backend Ktor, Rotas, Configuração do BD, Exposed e Migrations.
  * `gradle/libs.versions.toml` - Gerenciamento centralizado de dependências (Version Catalog).
  * `docker-compose.yml` - Infraestrutura do banco de dados.
