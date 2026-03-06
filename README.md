# ForumHub API

API REST desenvolvida com **Java e Spring Boot** para gerenciamento de tópicos de um fórum.

O projeto permite **criar, listar, atualizar, detalhar e excluir tópicos**, além de possuir **autenticação com JWT** para proteger os endpoints.

---

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- MySQL
- Flyway
- JWT
- Maven

---

## Como executar o projeto

1. Clone o repositório

git clone https://github.com/murillofes/forumhub.git
cd forumhub

Configure o banco de dados no arquivo:

src/main/resources/application.properties

Exemplo:

spring.datasource.url=jdbc:mysql://localhost:3306/forumhub
spring.datasource.username=root
spring.datasource.password=root

Execute o projeto

mvn spring-boot:run

A aplicação será iniciada em:

http://localhost:8080
Autenticação

A API utiliza JWT para autenticação.

Login

POST

/login

Body:

{
  "login": "usuario",
  "senha": "123456"
}

Resposta:

{
  "token": "JWT_TOKEN"
}

Para acessar os endpoints protegidos, envie o token no header:

## 📌 Exemplos de Endpoints

Abaixo estão as rotas disponíveis na aplicação.

| Método | Endpoint | Acesso | Descrição |
|------|------|------|------|
| POST | `/login` | 🔓 Público | Recebe login e senha, devolve o Token JWT |
| GET | `/topicos` | 🔓 Público | Lista todos os tópicos |
| GET | `/topicos/{id}` | 🔓 Público | Detalha um tópico específico pelo ID |
| POST | `/topicos` | 🔒 Protegido | Cria um novo tópico (Autor via token) |
| PUT | `/topicos/{id}` | 🔒 Protegido | Atualiza dados de um tópico |
| DELETE | `/topicos/{id}` | 🔒 Protegido | Exclui um tópico do sistema |

---

Autor

Murillo Freire Espírito Santo
