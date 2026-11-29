# Marketplace

## Sobre o projeto

O **Marketplace** é uma aplicação desenvolvida com o objetivo de conectar compradores e vendedores em uma plataforma digital.

A proposta é construir uma mini marketplace onde vendedores possam disponibilizar seus produtos para comercialização e compradores possam explorar as ofertas, consultar informações e realizar compras.

O projeto será desenvolvido com Java e Spring Boot, aplicando boas práticas de desenvolvimento backend, princípios de arquitetura de software e organização modular.

## Tecnologias utilizadas

- **Java 21** – Linguagem de programação.
- **Spring Boot** – Framework para desenvolvimento da aplicação backend.
- **Gradle** – Gerenciamento de dependências e build.
- **PostgreSQL** – Banco de dados relacional.
- **Liquibase** – Versionamento e execução de alterações do schema do banco de dados (migrations).
- **Docker Compose** – Execução local do PostgreSQL em container.

## Funcionalidades previstas

### Compradores

- Cadastro de compradores.
- Autenticação e gerenciamento de acesso.
- Consulta de produtos disponíveis.
- Pesquisa e filtros de produtos.
- Realização de pedidos.
- Acompanhamento dos pedidos.

### Vendedores

- Cadastro de vendedores.
- Gerenciamento de produtos.
- Cadastro e atualização de produtos.
- Controle de estoque.
- Gerenciamento de pedidos recebidos.

### Plataforma

- Integração entre compradores e vendedores.
- Gerenciamento de usuários.
- Catálogo de produtos.
- Gerenciamento de pedidos e seus respectivos status.

## Arquitetura

A aplicação será estruturada como um **monólito modular**. O sistema será implantado como uma única aplicação, mas organizado em módulos de negócio para manter responsabilidades separadas e facilitar a evolução.

Módulos conceituais previstos:

- **Identity:** identidade, autenticação e acesso.
- **Seller:** cadastro e operações de vendedores.
- **Catalog:** produtos e catálogo.
- **Cart:** carrinho de compras.
- **Order:** pedidos.
- **Payment:** pagamentos.
- **Notification:** notificações.
- **Shared:** componentes compartilhados entre módulos, quando necessário.

Dentro dos módulos, a organização seguirá a separação de responsabilidades em camadas, conforme a necessidade:

- **Controller:** exposição dos endpoints REST.
- **Service:** regras de negócio e orquestração dos casos de uso.
- **Repository:** acesso e persistência dos dados.
- **Entity:** representação do domínio persistido.
- **DTO:** objetos de entrada e saída da API.

## Pré-requisitos

Antes de executar o projeto, é necessário ter instalado:

- Java 21.
- Docker e Docker Compose.
- Gradle não é necessário, pois o projeto utiliza o Gradle Wrapper.

## Configuração do ambiente

### 1. Configurar o PostgreSQL

Na raiz do projeto, crie o arquivo local `.env` a partir do arquivo de exemplo:

**Windows (PowerShell):**

```powershell
Copy-Item .env.example .env
```

**Linux/macOS:**

```bash
cp .env.example .env
```

Revise os valores do arquivo `.env` conforme seu ambiente. Esse arquivo fornece as variáveis utilizadas pelo Docker Compose para criar o banco PostgreSQL.

Suba o banco de dados:

```bash
docker compose up -d
```

Para verificar os serviços:

```bash
docker compose ps
```

### 2. Configurar as variáveis da aplicação

O Spring Boot utiliza as seguintes variáveis de ambiente para configurar a conexão com o PostgreSQL:

| Variável | Descrição | Exemplo |
|---|---|---|
| `DB_URL` | URL de conexão com o banco PostgreSQL. | `jdbc:postgresql://localhost:5432/marketplace` |
| `DB_USERNAME` | Usuário do banco de dados. | `developer` |
| `DB_PASSWORD` | Senha do usuário do banco de dados. | Defina a senha configurada no PostgreSQL. |

Exemplo de configuração no ambiente de execução:

```properties
DB_URL=jdbc:postgresql://localhost:5432/marketplace
DB_USERNAME=developer
DB_PASSWORD=sua_senha
```

Essas variáveis devem ser configuradas no ambiente em que a aplicação será executada, por exemplo, na configuração de execução do IntelliJ IDEA ou no terminal.

**Importante:**

- O Docker Compose carrega automaticamente o arquivo `.env` da raiz do projeto.
- O Spring Boot **não carrega automaticamente** esse arquivo `.env`. As variáveis `DB_URL`, `DB_USERNAME` e `DB_PASSWORD` precisam estar disponíveis no ambiente do processo Java.
- A variável `DB_PASSWORD` é obrigatória.
- Não adicione o arquivo `.env` nem credenciais reais ao Git. O arquivo `.env.example` deve conter apenas valores de exemplo.

### 3. Configuração do Spring Boot

A conexão com o banco é definida em `src/main/resources/application.yaml` por meio de placeholders:

```yaml
spring:
  datasource:
    url: ${DB_URL:jdbc:postgresql://localhost:5432/marketplace}
    username: ${DB_USERNAME:developer}
    password: ${DB_PASSWORD}
    driver-class-name: org.postgresql.Driver

  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: true
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
```

O Hibernate utiliza `ddl-auto: validate` para validar o mapeamento das entidades em relação ao schema existente. Ele não deve criar ou atualizar automaticamente a estrutura do banco.

O **Liquibase** será responsável por controlar as alterações do schema por meio de migrations versionadas. Assim, a evolução do banco fica registrada e reproduzível entre os ambientes.

## Executando o projeto

Após iniciar o PostgreSQL e configurar as variáveis de ambiente da aplicação, execute o projeto com o Gradle Wrapper.

**Windows:**

```powershell
.\\gradlew.bat bootRun
```

**Linux/macOS:**

```bash
./gradlew bootRun
```

Para executar os testes e validar o build:

**Windows:**

```powershell
.\\gradlew.bat clean build
```

**Linux/macOS:**

```bash
./gradlew clean build
```

## Objetivo do projeto

Além de implementar uma mini marketplace funcional, o projeto tem como objetivo aplicar conceitos e boas práticas de desenvolvimento backend com Java, incluindo:

- Desenvolvimento de APIs REST.
- Programação orientada a objetos.
- Spring Data JPA e Hibernate.
- Modelagem de banco de dados relacional.
- Versionamento de schema com Liquibase.
- Validação e tratamento de exceções.
- Testes automatizados.
- Boas práticas de código e princípios SOLID.
- Containerização com Docker.

---

**Status:** Em desenvolvimento.
