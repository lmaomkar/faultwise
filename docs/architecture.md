# Architecture

faultwise accepts errors fast and processes them later. The SDK gets a reply in
milliseconds; grouping, ML and AI run behind a queue.

```mermaid
flowchart LR
    SDK[App + SDK] --> Edge[Edge Worker<br/>Phase 3]
    Edge --> Ingest[Ingest API]
    Ingest --> Queue[(Redis Streams)]
    Queue --> Workers[Workers<br/>group, count, alert]
    Workers --> DB[(PostgreSQL<br/>+ pgvector)]
    Workers --> ML[ML service<br/>Phase 4]
    Workers --> Agent[AI agent<br/>Phase 5]
    Agent --> GitHub[GitHub<br/>fix PRs]
    Dashboard[Dashboard] --> API[Issues REST API]
    API --> DB
```

## Life of one error

1. **Capture**: the SDK catches an exception and sends it with the project's API key.
2. **Accept**: the ingest API checks the key, size and rate limit, scrubs personal
   data, puts the event on the queue, and replies `202 Accepted`.
3. **Process**: a worker stores the event (idempotently, so retries never double-count)
   and groups it into an issue by fingerprint; ML grouping arrives in Phase 4.
4. **Alert**: new issues, regressions and spikes trigger notifications.
5. **Explain**: from Phase 5, an AI agent reads the code and recent commits and
   writes a root-cause note; it opens a fix PR only when a person asks.

## Components

| Component | Tech | Folder |
| --- | --- | --- |
| Core: ingest, workers, REST API | Java 25, Spring Boot, Maven, Spring Modulith | `apps/core` |
| ML service | Python, FastAPI, uv | `apps/ml` |
| AI agent | Python | `apps/agent` |
| Edge ingest | Cloudflare Workers, TypeScript | `apps/edge` |
| Dashboard | React, TypeScript, Vite | `apps/dashboard` |
| Database | PostgreSQL with pgvector | `infra/` |
| Queue | Redis Streams | `infra/` |

## Design rules

- Every external technology sits behind an interface (ports and adapters),
  so swapping Redis for Kafka or one LLM for another touches one adapter.
- The core stays stateless so it can run as several instances behind a load balancer.

Decisions and their reasons are in [`docs/adr`](adr/).
