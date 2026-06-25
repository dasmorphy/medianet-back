# Medianet — Prueba técnica bancaria (Backend)

Solución backend en **Java 17 + Spring Boot 3.5** con arquitectura de **2 microservicios** independientes y base de datos relacional **PostgreSQL**.

```
medianet/
├── clients/                 # Microservicio de Clientes (Cliente, Persona)   -> puerto 8081
├── accounts/                # Microservicio de Cuentas (Cuenta, Movimiento)  -> puerto 8082
├── db/init-multiple-dbs.sh  # Crea clientsdb y accountsdb en PostgreSQL
└── docker-compose.yml       # Orquesta postgres + clients + accounts
```

## Arquitectura

- **Patrones:** Repository, capa de Servicio (interfaz + impl), DTOs y manejo centralizado de excepciones (`@RestControllerAdvice`).
- **Paquetes por microservicio:** `config`, `controller`, `service`, `repository`, `entity`, `dto`, `exception` (y `client` en accounts).
- **Comunicación entre microservicios:** el microservicio de **Cuentas** llama al de **Clientes** mediante `RestClient` (`ClienteClient`) para validar la existencia del cliente al crear cuentas y para obtener su nombre en los reportes. La URL base es configurable con `clients.service.url` / `CLIENTS_SERVICE_URL`.

## Modelo de dominio

| Entidad | Notas |
|---|---|
| `Persona` (`@MappedSuperclass`) | nombre, género, edad, identificación (UK), dirección, teléfono |
| `Cliente extends Persona` | `clienteId` (PK/UK), password, estado |
| `Cuenta` | `numeroCuenta` (PK/UK), tipoCuenta (`AHORRO`/`CORRIENTE`), saldoInicial, estado, `clienteId` (referencia lógica) |
| `Movimiento` | `id` (PK), fecha, tipoMovimiento (`CREDITO`/`DEBITO`), valor (`+` depósito / `-` retiro), saldo resultante, `@ManyToOne Cuenta` |

## Endpoints

**Clientes** (`http://localhost:8081`)

| Verbo | Ruta |
|---|---|
| GET | `/clientes` · `/clientes/{clienteId}` |
| POST | `/clientes` |
| PUT | `/clientes/{clienteId}` |
| PATCH | `/clientes/{clienteId}` |
| DELETE | `/clientes/{clienteId}` |

**Cuentas** (`http://localhost:8082`)

| Verbo | Ruta |
|---|---|
| GET | `/cuentas` · `/cuentas/{numeroCuenta}` |
| POST / PUT / PATCH / DELETE | `/cuentas` · `/cuentas/{numeroCuenta}` |
| GET / POST / DELETE | `/movimientos` · `/movimientos/{id}` |
| GET | `/reportes?cliente={id}&fechaInicio={yyyy-MM-dd}&fechaFin={yyyy-MM-dd}` |

> **Movimientos:** por integridad del saldo es un registro histórico; se exponen GET/POST/DELETE. Una corrección se hace con un movimiento compensatorio, no editando el histórico.

### Reglas de negocio

- **F3 — Validación de saldo:** al registrar un retiro (valor negativo) que deja el saldo en negativo se lanza `SaldoNoDisponibleException` → respuesta JSON `400` con mensaje `"Saldo no disponible"`.
- **F4 — Reporte (Estado de Cuenta):** devuelve registros con las claves `Fecha`, `Cliente`, `NumeroCuenta`, `Tipo`, `SaldoInicial`, `Estado`, `Movimiento`, `SaldoDisponible`.
- **Manejo centralizado de excepciones:** todas las respuestas de error (validación de campos, recurso no encontrado, duplicados, saldo no disponible, fallo de comunicación) usan la estructura `ApiError` con `timestamp`, `status`, `error`, `message`, `path` y `validationErrors`.

## Documentación Swagger / OpenAPI

Con cada microservicio levantado:

- Clientes: `http://localhost:8081/swagger-ui.html` · OpenAPI: `http://localhost:8081/v3/api-docs`
- Cuentas:  `http://localhost:8082/swagger-ui.html` · OpenAPI: `http://localhost:8082/v3/api-docs`

## Ejecución con Docker

```bash
docker compose up --build
```

Levanta PostgreSQL (con las bases `clientsdb` y `accountsdb`) y ambos microservicios, configurando las variables de entorno para la comunicación interna (`accounts` → `http://clients:8081`).

## Ejecución local (sin Docker)

Requiere un PostgreSQL en `localhost:5432` con las bases `clientsdb` y `accountsdb` (usuario/clave `postgres`/`postgres`, o ajusta las variables `SPRING_DATASOURCE_*`).

```bash
# Terminal 1
cd clients  && ./mvnw spring-boot:run
# Terminal 2
cd accounts && ./mvnw spring-boot:run
```

## Pruebas

```bash
cd clients  && ./mvnw test     # prueba de servicio (Mockito) + pruebas de controlador (MockMvc)
cd accounts && ./mvnw test     # prueba de servicio F3 + controlador + integración F6 (flujo completo + saldo)
```

Las pruebas usan **H2 en memoria** (perfil de test) y mockean la comunicación entre microservicios, por lo que no requieren PostgreSQL ni el otro servicio en ejecución.
