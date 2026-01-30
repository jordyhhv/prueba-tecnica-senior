# 📘 Prueba Técnica Backend – API Bancaria (Spring Boot)

## 📌 Descripción general
Este proyecto implementa una **API bancaria** basada en **arquitectura de microservicios**, desarrollada con **Spring Boot y Java 17**, que permite:

- Gestión de **Clientes**
- Gestión de **Cuentas**
- Registro de **Movimientos**
- Consulta de **Estado de Cuenta** por rango de fechas
- Comunicación **asíncrona** entre microservicios
- Persistencia en bases de datos independientes
- Pruebas unitarias y de integración
- Despliegue mediante **Docker Compose**

El diseño sigue buenas prácticas de **DDD**, **database-per-service**, **arquitectura orientada a eventos** y **testing por capas**.

---

##  Arquitectura

### Microservicios
| Servicio | Responsabilidad | Base de Datos |
|--------|-----------------|---------------|
| ms-clientes | CRUD de clientes (persona + cliente) | clientesdb |
| ms-cuentas | Cuentas, movimientos y reportes | cuentasdb |

### Comunicación
- Comunicación **asíncrona** mediante **RabbitMQ**
- Eventos: `CREATED`, `UPDATED`, `DELETED`
- `ms-cuentas` mantiene un *read-model* local (`cliente_ref`)

---

## 🛠️ Tecnologías
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- Spring AMQP (RabbitMQ)
- PostgreSQL
- Flyway
- JUnit 5 / Mockito
- Testcontainers
- Maven
- Docker / Docker Compose

---

## 🚀 Ejecución del proyecto

### Requisitos
- Docker y Docker Compose
- Java 17 (opcional)

### Levantar servicios
```bash
docker compose up -d --build
```

### URLs
| Servicio | URL |
|--------|-----|
ms-clientes | http://localhost:8081/api |
ms-cuentas | http://localhost:8082/api |
RabbitMQ UI | http://localhost:15672 (guest / guest) |

---

##  API – Endpoints

### Clientes
`POST /api/clientes`
```json
{
  "nombre": "Jose Lema",
  "genero": "M",
  "edad": 30,
  "identificacion": "171717",
  "direccion": "Otavalo sn y principal",
  "telefono": "098254785",
  "contrasena": "1234",
  "estado": true
}
```

`GET /api/clientes/{clienteId}`  
`GET /api/clientes`  
`PUT /api/clientes/{clienteId}`  
`DELETE /api/clientes/{clienteId}`  

---

### Cuentas
`POST /api/cuentas`
```json
{
  "numeroCuenta": "478758",
  "tipoCuenta": "AHORRO",
  "saldoInicial": 2000,
  "estado": true,
  "clienteId": "UUID_DEL_CLIENTE"
}
```

`GET /api/cuentas/{numeroCuenta}`  
`GET /api/cuentas`  

---

###  Movimientos
`POST /api/movimientos`
```json
{
  "fecha": "2022-02-10",
  "tipoMovimiento": "RETIRO",
  "valor": -575,
  "numeroCuenta": "478758"
}
```

📌 Regla de negocio:
- Si el saldo es insuficiente en cuentas de tipo Ahorro → **HTTP 409 – Saldo no disponible**


---

### 📊 Reporte Estado de Cuenta
`GET /api/reportes?clienteId=UUID&fechaDesde=YYYY-MM-DD&fechaHasta=YYYY-MM-DD`

Alternativa:
`GET /api/reportes?clienteId=UUID&fecha=YYYY-MM-DD,YYYY-MM-DD`

---

## Pruebas

### Tipos
- Unitarias (dominio y endpoints)
- Integración (PostgreSQL real con Testcontainers)

### Ejecutar
```bash
mvn clean test
```

### Reportes
- Surefire: `target/surefire-reports`
- Coverage HTML (JaCoCo):
```
target/site/jacoco/index.html
```

---

## 🐳 Base de Datos
- Bases independientes por microservicio
- Script requerido incluido:
```
BaseDatos.sql
```

---

## 🧠 Decisiones de diseño
- Database-per-service
- Event-driven architecture
- Consistencia eventual
- Separación estricta de capas
- Tests reproducibles y aislados

---

##  Entregables
- Código fuente
- Docker Compose
- Script BaseDatos.sql
- Pruebas unitarias e integración
- Reporte HTML de cobertura

---

##  Autor
Prueba técnica Backend – Nivel Senior - Jordy Hernandez V.
