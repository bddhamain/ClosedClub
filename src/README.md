# ClosedClub

## In this file, I asked AI to provide all the necessary info to run the application on your device

Spring Boot REST API for participants and one-time QR codes (UUID), backed by PostgreSQL in Docker.

## Prerequisites
- Java 25
- Maven
- Docker

## 1. Start PostgreSQL in Docker

```bash
docker run -d --name lms-postgres \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  -e POSTGRES_DB=lms \
  -p 5432:5432 \
  -v lms-pgdata:/var/lib/postgresql \
  postgres
```

## 2. Configure environment variable
Set `DB_PASSWORD=postgres` in your run configuration (or IDE environment variables).

## 3. Run
```bash
mvn spring-boot:run
```

Tables are created automatically via `spring.jpa.hibernate.ddl-auto=update`.

## Endpoints
### Participants
- `POST /api/participants`
- `GET /api/participants`
- `GET /api/participants/{id}`
- `PUT /api/participants/{id}`
- `DELETE /api/participants/{id}`

### QR Codes
- `POST /api/qr-codes/generate/{participantId}`
- `GET /api/qr-codes`
- `GET /api/qr-codes/{id}`
- `DELETE /api/qr-codes/{id}`
- `POST /api/qr-codes/login/{qrCodeId}` — one-time login; marks code as used and returns the participant

## Initial data
Insert manually via DBeaver or SQL:
```sql
INSERT INTO participants (id, first_name, last_name, email, created_at)
VALUES (gen_random_uuid(), 'Ivan', 'Ivanov', 'ivan@example.com', now());
```