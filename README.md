# МОК - Міжнародний олімпійський комітет

Веб-додаток для управління даними про олімпійські ігри, види спорту та спортсменів.

## Запуск

```bash
# Запустити PostgreSQL
docker compose up -d postgres

# Запустити додаток
mvn spring-boot:run "-Dspring-boot.run.profiles=dev"
```

Додаток: <http://localhost:8080>

## Тестові користувачі

| Роль  | Логін   | Пароль       |
|-------|---------|--------------|
| Admin | `admin` | `Admin@2025` |
| User  | `user`  | `User@2025`  |

## Технології

Spring Boot 3.5.8 • Java 21 • PostgreSQL 17 • Thymeleaf • Maven • Docker
