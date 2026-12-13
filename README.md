# BaoziStore API

API REST de uma loja, desenvolvida em **Java 17** com **Spring Boot 3** como projeto da graduação em Engenharia de Software (UNINTER).

## Funcionalidades

Cadastro, consulta e exclusão de **clientes**, **produtos** e **pedidos**, com validação dos dados de entrada e tratamento centralizado de erros.

## Tecnologias

Java 17 · Spring Boot 3.5 · Spring Web · Spring Data JPA · Bean Validation · MySQL · Maven

## Arquitetura

Organizada em camadas: `controller` (endpoints REST) → `service` (regras de negócio) → `repository` (acesso a dados com JPA) → `entity` (modelos).

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| POST | `/clientes` | Cadastra um cliente |
| GET | `/clientes` | Lista os clientes |
| GET | `/clientes/{id}` | Busca um cliente |
| DELETE | `/clientes/{id}` | Remove um cliente |
| POST | `/produtos` | Cadastra um produto |
| GET | `/produtos` | Lista os produtos |
| GET | `/produtos/{id}` | Busca um produto |
| DELETE | `/produtos/{id}` | Remove um produto |
| POST | `/pedidos` | Cria um pedido |
| GET | `/pedidos` | Lista os pedidos |
| GET | `/pedidos/{id}` | Busca um pedido |
| DELETE | `/pedidos/{id}` | Remove um pedido |

## Como rodar

Pré-requisitos: Java 17 e MySQL rodando em `localhost:3306`.

```bash
cd baozistore
export DB_USERNAME=root
export DB_PASSWORD=sua_senha
./mvnw spring-boot:run
```

O banco `bd_baozistore` é criado automaticamente na primeira execução. A API sobe em `http://localhost:8080`.

## Autora

Juliza Gnoatto · [LinkedIn](https://www.linkedin.com/in/juliza-gnoatto) · [Portfólio](https://juli2702.github.io/portfolio/)
