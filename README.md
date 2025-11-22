# Challenge – Percentage Calculator API

Microservicio para cálculo dinámico de porcentajes y registro asincrónico del historial de llamadas.  
Construido con **arquitectura hexagonal**, Redis como caché y PostgreSQL para persistencia.

---

## 🐳 Imagen Docker Disponible

La imagen del microservicio ya está publicada en Docker Hub:

```
docker pull carlosyz1997/challengepercentage:latest
```

Esto permite levantar el entorno completo sin necesidad de compilar:

```
docker compose up -d
```

---

## 📁 Estructura del Proyecto (Hexagonal)

```
challenge-percentage/
├── application/
│   ├── usecase/
│   ├── service/
├── domain/
│   ├── model/
│   ├── service/
│   ├── repository/
│   └── gateway/
├── infrastructure/
│   ├── web/
│   ├── mapper/
│   ├── external/
│   ├── cache/
│   ├── persistence/
│   └── config/
├── resources/
└── build.gradle
```

## 🚀 Cómo levantar el proyecto

### 1. Compilar y correr tests
```
./gradlew clean build test
```

### 2. Ejecutar localmente
```
-Dspring.profiles.active=local
```

### 3. Construir la imagen Docker
```
docker build -t challengepercentage .
```

O utilizar directamente la imagen publicada:

```
docker pull carlosyz1997/challengepercentage:latest
```

### 4. Levantar todo con Docker Compose
```
docker compose up -d
```

Servicios incluidos:

| Servicio      | Puerto | Descripción |
|---------------|--------|-------------|
| API           | 8080   | Microservicio |
| PostgreSQL    | 5435   | Historial |
| Redis         | 6379   | Caché |

---

## 🌐 Endpoints

### POST /api/v1/calculator/calculate
```
{
  "number1": 10,
  "number2": 20
}
```

### GET /api/v1/calculator/history

---
## 📘 Swagger (OpenAPI)

Puedes visualizar toda la documentación de la API aquí:

👉 **http://localhost:8080/swagger-ui.html**  
👉 **http://localhost:8080/swagger-ui/index.html**

Incluye:

- Modelos
- Ejemplos de request/response
- Pruebas directas desde el navegador

---

## 🧪 Tests
```
./gradlew test
```

## ⚙️ Tecnologías
Java 21, Spring Boot 3, Redis, PostgreSQL, Docker, Swagger, JUnit, Mockito.

---

## 📝 Notas

- El porcentaje se obtiene desde un servicio externo y se cachea.
- Si el servicio externo falla → se usa caché.
- Si también falla el caché → se lanza `WebException`.
- El historial se registra de manera **asíncrona** mediante `@Async`.
