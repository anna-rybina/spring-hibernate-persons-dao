# JPA Repository DAO с @Query

Проект демонстрирует реализацию слоя DAO с использованием Spring Data JPA Repositories и JPQL запросов через аннотацию @Query.
Это переработанная версия предыдущего проекта "Слой DAO c Hibernate",
где EntityManager заменен на Spring Data JPA, а все запросы явно описаны на JPQL.

## Основные методы API
```
GET /persons/by-city?city=Moscow - поиск людей по городу

GET /persons/younger-than?age=30 - поиск людей младше указанного возраста (сортировка по возрастанию)

GET /persons/by-name-surname?name=Иван&surname=Иванов - поиск человека по имени и фамилии (возвращает Optional)
```
## Технологии
- Java 17

- Spring Boot 3.2.5

- Spring Data JPA

- Hibernate 6.4.4

- PostgreSQL 15

- Docker & Docker Compose

- Maven
