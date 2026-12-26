# Getting Started User Guide

## 1. Prerequisites
- JDK 17+
- Apache Maven 3.9+
- Optional: MySQL 8 (or Docker Desktop for `deployment/docker-compose.yml`)

## 2. Build & Run Tests
```powershell
mvn clean test
```

## 3. Start Backend
**Quick local start (in-memory H2 `dev` profile):**
```powershell
.\scripts\run-dev.ps1
```
**MySQL 8 via Docker Compose:**
```powershell
docker compose -f deployment/docker-compose.yml up --build
```

## 4. Start JavaFX Desktop Client
```powershell
.\scripts\run-desktop.ps1
```
Confirm the header badge shows **Connected** (`http://localhost:8080`).

## 5. Run a Sample Analysis
1. Select crop **Tomato**, growth stage **VEGETATIVE**.
2. Set Soil pH `5.8`, Temperature `22`.
3. Check **Yellowing Leaves (Chlorosis)** and **Stunted Growth**.
4. Click **Analyze Problem** to see **Possible Nitrogen Deficiency** with its weighted condition breakdown, crop pH alert, recommendation, and preventive measures.
