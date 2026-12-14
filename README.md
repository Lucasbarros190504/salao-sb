# API para gerenciamento de clientes de um salão de beleza

Esta API REST gerencia os clientes de um salão, permitindo cadastrá-los, consultá-los, atualizar seus dados e removê-los.

### Funcionalidades
- Cadastrar cliente
- Listar clientes
- Buscar cliente por ID
- Atualizar cliente
- Remover cliente

### Tecnologias Utilizadas 
 - Java 21
 - Spring Boot 4.1.1
 - Spring Data JPA
 - Spring Web MVC
 - Jakarta Bean Validation
 - PostgreSQL
 - Maven
 - JUnit
 - Mockito
 - OpenAPI 3
 - Swagger UI, integrado pelo springdoc-openapi 3.2.0



 ### Ferramentas utilizadas
 - IntelliJ IDEA
 - Postman, para testar as requisições
 - Git e GitHub, para versionamento e hospedagem do código
 - pgAdmin, para administrar o banco de dados

### Pré-requisitos
- Java 21
- PostgreSQL

### Configuração do banco de dados
- Crie no PostgreSQL um banco chamado salao_sb. Antes de iniciar a API, configure a variável de ambiente DB_PASSWORD com a senha do usuário postgres.

### Como executar
 No PowerShell, na pasta principal do projeto, execute os comandos abaixo:
```powershell
$env:DB_PASSWORD="SUA_SENHA"
.\mvnw.cmd spring-boot:run
```
Com a aplicação em execução, acesse a documentação interativa em: [Swagger UI](http://localhost:8080/swagger-ui/index.html).

### Executar os testes

 No PowerShell, na pasta principal do projeto, execute: 
 
```powershell
.\mvnw.cmd test
```