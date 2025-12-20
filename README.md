# Spring Boot Hibernate DAO с Flyway миграциями

Приложение для работы с базой данных через Hibernate и Flyway в Spring Boot.

## Задание
Дополнительная задача: адаптация приложения для совместной работы Hibernate и Flyway миграций.

## Технологии
- Java 17
- Spring Boot 3.2.5
- Hibernate/JPA
- Flyway 9.22.3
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
│ ├── migrations/ # SQL-миграции Flyway
│ │ ├── V1__Create_persons_table.sql
│ │ └── V2__Insert_test_data.sql
│ └── application.yaml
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
Или через IDE (класс **HibernateDaoApplication**).

## Миграции Flyway
### Существующие миграции:
1. **V1__Create_persons_table.sql** — создание таблицы ```persons```

2. **V2__Insert_test_data.sql** — добавление 5 тестовых записей

### Поведение при запуске:
- **Первый запуск:** Flyway создаёт таблицу ```flyway_schema_history```, выполняет миграции V1 и V2

- **Последующие запуски:** Flyway проверяет, что миграции уже выполнены, и пропускает их

### Проверка выполненных миграций:
```bash
docker exec -it persons-dao-db psql -U postgres -d persons_db -c "SELECT * FROM flyway_schema_history;"
```
### Использование
#### Основной endpoint
```text
GET /persons/by-city?city={название_города}
```
#### Пример: ``` http://localhost:8080/persons/by-city?city=Moscow```

#### Пример ответа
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
- База данных: PostgreSQL на порту 5432

- Приложение: Spring Boot на порту 8080

- Flyway: автоматическое управление миграциями

- Hibernate: только валидация схемы (```ddl-auto: validate```)

## Добавление новых миграций
1. Создайте файл в ```src/main/resources/migrations/```

2. Имя файла: ```V3__Описание_миграции.sql``` (номер последовательный)

3. Перезапустите приложение

## Особенности реализации
- Flyway управляет структурой БД и тестовыми данными

- Hibernate Entity соответствует созданной Flyway таблице

- DataInitializer удалён (данные добавляются через SQL-миграции)

- При перезапуске данные сохраняются