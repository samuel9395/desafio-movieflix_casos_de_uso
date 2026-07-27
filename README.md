# MovieFlix API - Casos de Uso

API REST em Spring Boot para o desafio MovieFlix, com autenticacao OAuth2, controle de acesso por perfil e persistencia em H2 no perfil de teste.

## Objetivo

Implementar os casos de uso descritos no enunciado para:

- listar generos
- listar filmes com paginacao e filtro por genero
- obter detalhes de filme
- inserir avaliacao de filme

Documento de referencia: [docs/ENUNCIADO.md](docs/ENUNCIADO.md)

## Stack

- Java 21
- Spring Boot 4.0.6
- Spring Web MVC
- Spring Data JPA
- Spring Security + OAuth2 Authorization Server + Resource Server
- H2 Database
- Maven
- JUnit + MockMvc

## Estrutura principal

- Codigo-fonte: [src/main/java/com/devsuperior/movieflix](src/main/java/com/devsuperior/movieflix)
- Configuracao: [src/main/resources/application.yaml](src/main/resources/application.yaml)
- Carga inicial de dados: [src/main/resources/import.sql](src/main/resources/import.sql)
- Testes de integracao (controllers): [src/test/java/com/devsuperior/movieflix/controllers](src/test/java/com/devsuperior/movieflix/controllers)
- Collection Postman: [postman/desafio_movieflix_casos_de_uso.postman_collection.json](postman/desafio_movieflix_casos_de_uso.postman_collection.json)

## Requisitos

- Java 21 instalado e ativo no terminal
- Maven instalado no sistema

Observacao: este workspace nao contem a pasta .mvn, portanto o comando ./mvnw nao funciona aqui. Use mvn.

## Como executar

1. Entrar na pasta do projeto

```bash
cd /home/samuel-freitas/workstation/java-spring-expert/modulo1/desafio-movieflix_casos_de_uso
```

2. Subir a aplicacao

```bash
mvn spring-boot:run
```

Configuracoes importantes:

- porta padrao: 8080
- profile padrao: test
- H2 console (profile test): /h2-console

## Autenticacao

A API usa token Bearer obtido no endpoint OAuth2:

- POST /oauth2/token

Parametros usados no projeto:

- grant_type=password
- client_id=myclientid
- username=<email do usuario>
- password=<senha do usuario>

Credenciais padrao do client (application.yaml):

- client_id: myclientid
- client_secret: myclientsecret

Usuarios carregados pelo import.sql:

- VISITOR: bob@gmail.com / 123456
- MEMBER: ana@gmail.com / 123456

Exemplo de obtencao de token:

```bash
curl -X POST "http://localhost:8080/oauth2/token" \
  -u myclientid:myclientsecret \
  -H "Accept: application/json;charset=UTF-8" \
  -d "grant_type=password" \
  -d "client_id=myclientid" \
  -d "username=bob@gmail.com" \
  -d "password=123456"
```

## Endpoints

### 1) Generos

- GET /genres
- Perfis: VISITOR, MEMBER
- Retorno: lista de generos

### 2) Filmes paginados (com filtro opcional)

- GET /movies
- Query params:
  - genreId (opcional, default 0)
  - page, size, sort (padrao Spring Pageable)
- Perfis: VISITOR, MEMBER
- Retorno: pagina com campo content

Exemplo:

```bash
curl "http://localhost:8080/movies?genreId=1&page=0&size=6" \
  -H "Authorization: Bearer <TOKEN>"
```

### 3) Detalhes do filme

- GET /movies/{id}
- Perfis: VISITOR, MEMBER
- Retorno: dados do filme + genero + reviews

### 4) Reviews por filme

- GET /movies/{id}/reviews
- Perfis: VISITOR, MEMBER
- Retorno: lista de reviews do filme

### 5) Inserir review

- POST /reviews
- Perfil: MEMBER
- Body:

```json
{
  "text": "Gostei do filme!",
  "movieId": 1
}
```

- Retornos esperados:
  - 201 para dados validos
  - 422 para dados invalidos
  - 403 para usuario sem permissao

## Regras de negocio cobertas

- filmes ordenados por titulo na busca paginada
- filtro por genero quando genreId for informado
- review exige texto nao vazio
- filme inexistente retorna 404

## Tratamento de erros

Tratadores centralizados em [src/main/java/com/devsuperior/movieflix/controllers/exceptions/ResourceExceptionHandler.java](src/main/java/com/devsuperior/movieflix/controllers/exceptions/ResourceExceptionHandler.java):

- 404 Resource not found
- 400 Database exception
- 422 Validation exception

## Testes

Arquivos principais:

- [src/test/java/com/devsuperior/movieflix/controllers/GenreControllerIT.java](src/test/java/com/devsuperior/movieflix/controllers/GenreControllerIT.java)
- [src/test/java/com/devsuperior/movieflix/controllers/MovieControllerIT.java](src/test/java/com/devsuperior/movieflix/controllers/MovieControllerIT.java)
- [src/test/java/com/devsuperior/movieflix/controllers/ReviewResourceIT.java](src/test/java/com/devsuperior/movieflix/controllers/ReviewResourceIT.java)

Execucao (todos os testes):

```bash
mvn test
```

Execucao apenas de controllers:

```bash
mvn -Dtest='com.devsuperior.movieflix.controllers.*' test
```

## Postman

Importe os arquivos:

- [postman/desafio_movieflix_casos_de_uso.postman_collection.json](postman/desafio_movieflix_casos_de_uso.postman_collection.json)
- [postman/movieflix_env.postman_environment.json](postman/movieflix_env.postman_environment.json)

Defina a variavel host, por exemplo:

- http://localhost:8080
