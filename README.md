# Spring Boot Hibernate DAO

Приложение для работы с базой данных через Hibernate в Spring Boot.

## Задание
Реализация DAO-слоя для таблицы пользователей (PERSONS) с использованием Hibernate.

## Технологии
- Java 17
- Spring Boot 3.2.5
- Hibernate/JPA
- PostgreSQL 15
- Docker Compose

## Структура проекта
```
hibernate-dao/
├── src/main/java/com/github/annarybina/hibernatedao/
│ ├── entity/ # Сущности (Person, PersonId)
│ ├── repository/ # Репозиторий PersonRepository
│ └── controller/ # REST-контроллер PersonController
├── src/main/resources/
│ └── application.yml
├── docker-compose.yml
└── pom.xml
```

## Запуск проекта

1. **Запустите базу данных:**
   ```bash
   docker-compose up -d
   ```
2. **Запустите приложение:**
```bash
./mvnw spring-boot:run
```
Или через IDE (класс HibernateDaoApplication).

## Использование
**Основной endpoint**
```
GET /persons/by-city?city={название_города}
```
**Пример:**

http://localhost:8080/persons/by-city?city=Moscow

**Пример ответа**
```json
[
{
"name": "Иван",
"surname": "Иванов",
"age": 25,
"phoneNumber": "+79111234567",
"cityOfLiving": "Moscow"
}
]
```
## Конфигурация
- **База данных:** PostgreSQL на порту 5432

- **Приложение:** Spring Boot на порту 8080

- **Автоматическое создание таблиц:** включено (ddl-auto: update)
