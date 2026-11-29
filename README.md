# Marketplace

## Sobre o projeto

O **Marketplace** é uma aplicação desenvolvida com o objetivo de conectar compradores e vendedores em uma plataforma digital.

A proposta é construir uma mini marketplace onde vendedores possam disponibilizar seus produtos para comercialização e compradores possam explorar as ofertas, consultar informações e realizar compras.

O projeto será desenvolvido utilizando Java e Spring Boot, seguindo boas práticas de desenvolvimento backend, organização em camadas e princípios de arquitetura de software.

## Tecnologias utilizadas

- **Java 21** – Linguagem de programação.
- **Spring Boot** – Framework para desenvolvimento da aplicação backend.
- **Gradle** – Gerenciamento de dependências e build.
- **PostgreSQL** – Banco de dados relacional.
- **Docker** – Containerização do banco de dados.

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

A aplicação será desenvolvida seguindo uma arquitetura em camadas, buscando manter a separação de responsabilidades e facilitar a manutenção e evolução do sistema.

Estrutura conceitual:

- **Controller:** responsável pela exposição dos endpoints REST.
- **Service:** responsável pelas regras de negócio.
- **Repository:** responsável pelo acesso e persistência dos dados.
- **Entity:** representação das entidades do domínio.
- **DTO:** objetos utilizados para transferência de dados entre as camadas.

## Pré-requisitos

Antes de executar o projeto, é necessário ter instalado:

- Java 21 ou superior.
- Docker e Docker Compose.
- Gradle (opcional, caso seja utilizado o Gradle Wrapper).

## Banco de dados

O projeto utiliza PostgreSQL como banco de dados relacional.

A configuração de conexão pode ser definida no arquivo `application.yaml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/marketplace
    username: DB_USERNAME
    password: ${DB_PASSWORD}

  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: true
```

### Variáveis de ambiente

A aplicação utiliza variáveis de ambiente para configurar a conexão com o banco de dados PostgreSQL, evitando o armazenamento de credenciais diretamente nos arquivos de configuração.

As seguintes variáveis devem ser configuradas no ambiente de execução da aplicação:

| Variável | Descrição | Exemplo |
|---|---|---|
| `DB_URL` | URL de conexão com o banco de dados PostgreSQL. | `jdbc:postgresql://localhost:5432/marketplace` |
| `DB_USERNAME` | Usuário utilizado para autenticação no banco de dados. | `developer` |
| `DB_PASSWORD` | Senha do usuário do banco de dados. | `sua_senha` |

**Exemplo de configuração:**

```properties
DB_URL=jdbc:postgresql://localhost:5432/marketplace
DB_USERNAME=developer
DB_PASSWORD=sua_senha
```

Essas variáveis são referenciadas no arquivo `application.yaml` por meio de placeholders do Spring Boot:

```yaml
spring:
  datasource:
    url: ${DB_URL:jdbc:postgresql://localhost:5432/marketplace}
    username: ${DB_USERNAME:developer}
    password: ${DB_PASSWORD}
    driver-class-name: org.postgresql.Driver
```

**Importante:**
- As variáveis devem estar configuradas no ambiente em que a aplicação será executada, como IntelliJ IDEA ou terminal.
- O Spring Boot não carrega automaticamente as variáveis definidas no arquivo `.env`.
- A variável `DB_PASSWORD` é obrigatória e deve ser informada no ambiente de execução.
- Não versionar credenciais ou senhas reais no repositório.


## Executando o projeto

Clone o repositório:

```bash
git clone https://github.com/amaurimotabrandao/Marketplace.git
```

Acesse a pasta do projeto:

```bash
cd marketplace
```

Inicie o banco de dados utilizando Docker Compose:

```bash
docker compose up -d
```

Execute a aplicação utilizando o Gradle Wrapper:

```bash
./gradlew bootRun
```

No Windows:

```bash
gradlew.bat bootRun
```

## Objetivo do projeto

Além de implementar uma mini marketplace funcional, o projeto tem como objetivo aplicar conceitos e boas práticas de desenvolvimento backend com Java, incluindo:

- Desenvolvimento de APIs REST.
- Programação orientada a objetos.
- Spring Data JPA e Hibernate.
- Modelagem de banco de dados relacional.
- Validação e tratamento de exceções.
- Testes automatizados.
- Boas práticas de código e princípios SOLID.
- Containerização com Docker.

---

**Status:** Em desenvolvimento.