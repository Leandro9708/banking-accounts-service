# Banking Accounts Service

API REST de dos microservicios para gestión de cuentas bancarias con comunicación asíncrona vía RabbitMQ.

## Arquitectura

```
┌─────────────────────────┐     RabbitMQ      ┌──────────────────────────┐
│  Client-Person Service  │  ──────────────►  │  Account-Movement Service │
│  (puerto 8081)          │    eventos async   │  (puerto 8082)           │
│                         │                    │                          │
│  - CRUD Persona/Cliente │                    │  - CRUD Cuentas          │
│  - ID auto-generado     │                    │  - Registro Movimientos  │
│  - Publicación eventos  │                    │  - Validación saldo      │
├─────────────────────────┤                    │  - Generación reportes   │
│  PostgreSQL: 5433       │                    ├──────────────────────────┤
└─────────────────────────┘                    │  PostgreSQL: 5434        │
                                                └──────────────────────────┘

RabbitMQ: exchange `client.exchange` → cola `client.queue`
Routing: client.created / client.updated / client.deleted
```

## Tecnologías

Java 21, Spring Boot 4.1.0, Spring Data JPA, Spring AMQP, PostgreSQL 16, Lombok, Docker.

## Inicio rápido

```bash
docker compose up -d --build
```

Servicios:
- `banking-client-service` → http://localhost:8081
- `banking-account-service` → http://localhost:8082
- `banking-rabbitmq` → http://localhost:15672 (guest/guest)

## Endpoints

### Clientes (8081)

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/clientes` | Crear cliente (clientId auto-generado) |
| GET | `/api/clientes` | Listar todos |
| GET | `/api/clientes/{clientId}` | Obtener por ID |
| PUT | `/api/clientes/{clientId}` | Actualizar |
| DELETE | `/api/clientes/{clientId}` | Eliminar |

### Cuentas y Movimientos (8082)

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/cuentas` | Crear cuenta (valida que el cliente exista) |
| GET | `/api/cuentas` | Listar todas |
| GET | `/api/cuentas/{accountNumber}` | Obtener por número |
| PUT | `/api/cuentas/{accountNumber}` | Actualizar |
| DELETE | `/api/cuentas/{accountNumber}` | Eliminar |
| POST | `/api/movimientos` | Registrar movimiento |
| GET | `/api/movimientos` | Listar movimientos |
| GET | `/api/reportes?cliente={id}&fecha={dd/MM/yyyy,dd/MM/yyyy}` | Reporte de estado de cuenta |

## Reglas de negocio

- **clientId auto-generado**: formato `CLI-XXXXXXXX`
- **Movimientos**: valor positivo → DEPOSIT, negativo → WITHDRAWAL
- **Saldo insuficiente**: devuelve `"Saldo no disponible"` (HTTP 400)
- **Valor cero**: rechazado (HTTP 400)
- **Cliente inexistente**: no se pueden crear cuentas (HTTP 404)
- **Comunicación asíncrona**: al crear/actualizar/eliminar un cliente se publica un evento en RabbitMQ; el servicio de cuentas lo recibe y lo registra en log

## Pruebas

```bash
mvn test -pl client-person-service
```

- `ClientTest` (4 tests) — unitarias sobre la entidad Cliente
- `ClientIntegrationTest` (2 tests) — integración vía HTTP con H2
- `MovementTest` (4 tests) — unitarias sobre la entidad Movimiento

## Seguridad

- Credenciales externalizadas en `.env` (`.gitignore`)
- Docker Compose usa `${VAR:-default}` con valores por defecto seguros
- RabbitMQ y PostgreSQL con autenticación configurable vía entorno

## Entregables

- `BaseDatos.sql` — esquema DDL + datos de prueba
- `Banking Accounts.postman_collection.json` — colección Postman con variables auto-generadas
- `docker-compose.yml`, `Dockerfile.client`, `Dockerfile.account` — despliegue en contenedores
- `.env.example` — referencia de variables de entorno
