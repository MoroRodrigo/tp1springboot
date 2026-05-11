# Serviço REST de Operações Matemáticas

Projeto desenvolvido utilizando Spring Boot para realização de operações matemáticas básicas através de serviços REST.

## Operações disponíveis

- Soma
- Subtração
- Multiplicação
- Divisão
- Exponenciação

## Tecnologias utilizadas

- Java 17
- Spring Boot
- Maven

## Execução

```bash
mvn spring-boot:run
```
---

# Exemplos de Endpoints

## Soma

### GET

```http
GET http://localhost:8080/calculadora/somar?numero1=10&numero2=5