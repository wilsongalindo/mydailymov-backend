# 🚀 MyDailyMov Backend

API REST para la gestión de movimientos financieros diarios.

---

## 📌 Descripción

MyDailyMov permite:

- Registrar ingresos y gastos
- Clasificar movimientos
- Consultar movimientos con paginación
- Autenticación segura con JWT
- Auditoría automática (fechas y usuario)

---

## 🧱 Tecnologías

- Java 17
- Spring Boot
- Spring Security (JWT)
- JPA / Hibernate
- MySQL
- Docker

---

## ⚙️ Configuración

La aplicación utiliza variables de entorno.

### Crear archivo `.env`

En la raíz del proyecto:

DB_USER=root
DB_PASSWORD=admin
JWT_SECRET=super_secret
```

⚠️ Usa un valor seguro para `JWT_SECRET` en entornos reales.

---

### 2. Construir el proyecto

```
mvn clean package
```

---

### 3. Levantar con Docker

```
docker-compose up --build

```

---

### 4. Probar la API

Abrir en el navegador:

```
http://localhost:8081
```

---

## 🔐 Autenticación

Login:

```
POST /auth/login
```

Usar el token:

```
Authorization: Bearer <token>


---

## 📌 Endpoints principales

### 📊 Movimientos

- POST `/api/dailymov`
- GET `/api/dailymov/{id}`
- GET `/api/dailymov?page=0&size=10`
- PUT `/api/dailymov/{id}`
- DELETE `/api/dailymov/{id}`

---

## 📦 Ejemplo de request


```
POST /api/dailymov
```

Body:

```json
{
  "amount": 1500.50,
  "description": "Pago",
  "movTypeId": 1
}
```

---

## ⚠️ Importante

No subir el archivo `.env` al repositorio.
