# perf-test-app

Small **Spring Boot** HTTP API for Gatling drills: builds an executable **JAR** (`mvn package`).

## Run locally

```powershell
cd "c:\Hari Projects\Pipeline\application"
mvn spring-boot:run
```

Defaults to **http://localhost:9080** (avoids common clashes with Jenkins on **8080** or other apps on **8081**).

## UI

Open **`/`** (same origin as the API): small landing page with links to JSON endpoints and a **Fetch /health** button.

## HTTP endpoints

| Method | Path | Notes |
|--------|------|--------|
| GET | `/health` | `{ "status": "UP" }` — cheap health check |
| GET | `/api/hello?name=world` | JSON hello + request counter |
| GET | `/api/work?iterations=10000` | Small CPU loop (`iterations` clamped **1 … 2_000_000**) |

Spring Actuator **GET** `/actuator/health` is also available.

## Fat JAR

```powershell
mvn package -q
java -jar target\perf-test-app-1.0.0-SNAPSHOT.jar
```

---

If your real app lives elsewhere, Jenkins can checkout that repo; this stays as a local reference service for the performance pipeline workspace.
