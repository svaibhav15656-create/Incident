# 🚨 Incident Manager

**Turn a flood of alerts into one incident, with one clear owner.**

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-backend-6DB33F)
![Status](https://img.shields.io/badge/status-in%20development-yellow)

An incident management backend for small software teams. When an app breaks, it is designed to group repeated alerts, assign the incident to the right engineer and escalate if nobody responds.

> **Status:** early development. The alert webhook is the first piece; the other features below are planned.

## The problem

One failure can raise hundreds of alerts, and in a small team everyone may assume someone else is handling it.

## Features

| Feature | Status |
|---|---|
| Alert webhook with request validation | ✅ Added |
| Alert storage in PostgreSQL | ⏳ Planned |
| Grouping duplicate alerts | ⏳ Planned |
| Routing by error type to an assignee | ⏳ Planned |
| Acknowledge and resolve | ⏳ Planned |
| Notifications and escalation to a backup team | ⏳ Planned |
| Kafka-based processing | ⏳ Planned |
| Tests, Docker and deployment | ⏳ Planned |

## Target architecture

```mermaid
flowchart LR
    A[Monitored app] -->|webhook| B[Alert API]
    B --> K[Kafka]
    K --> G[Grouping]
    G --> R[Routing]
    R --> N[Notify team and assignee]
    N --> D{Acknowledged in time?}
    D -->|Yes| F[Fix and resolve]
    D -->|No| E[Escalate to backup team]
    G <--> P[(PostgreSQL)]
```

## Planned routing rules

| Error type | Assignee |
|---|---|
| `DB_DOWN` | Database engineer |
| `PAYMENT_FAILED` | Backend developer |
| `DEPLOY_FAILED` | DevOps engineer |
| Unknown | On-call developer |

## Engineering goals

- **Idempotency:** a retried alert is stored only once.
- **Concurrency safety:** simultaneous duplicates create a single incident.
- **Reliability:** pending escalations survive a server restart.
- **Security:** each monitored service authenticates with its own key.

## Getting started

**Requirements:** JDK 21. Maven is not needed, as the wrapper is included.

```powershell
.\mvnw.cmd spring-boot:run     # Windows
```

```bash
./mvnw spring-boot:run         # Linux / macOS
```

The app starts on `http://localhost:8080`.

## API

### `POST /api/webhooks/alerts`

```json
{
  "eventId": "evt-1",
  "errorType": "DB_DOWN",
  "message": "Connection failed"
}
```

| Field | Required | Description |
|---|---|---|
| `eventId` | Yes | Identifier of this alert |
| `errorType` | Yes | Category of failure |
| `message` | No | Extra details |

| Response | Meaning |
|---|---|
| `202 Accepted` | Alert received |
| `400 Bad Request` | A required field is missing or blank |

> The endpoint has no authentication yet and does not save alerts. Do not expose it publicly.

## Author

**S. Vaibhav**, Computer Science undergraduate
[GitHub](https://github.com/svaibhav15656-create) · [Portfolio](https://vaibhav-portfolio-main-seven.vercel.app)
