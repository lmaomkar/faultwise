# 0001. Use a monorepo

- Status: Accepted
- Date: 2026-12-24

## Context

faultwise has a Java core, Python ML and AI services, a TypeScript edge worker,
a React dashboard and SDKs. One feature (for example, a new event field) touches
the SDK, the API, the database and the dashboard at the same time.

## Decision

Keep all parts in one repository, grouped by role: `apps/`, `sdks/`,
`contracts/`, `docs/`, `infra/`, `tools/`. Each app folder uses exactly one build tool.

## Alternatives considered

- One repo per service: clean boundaries, but a cross-cutting feature needs
  several pull requests merged in the right order, and shared contracts drift.

## Consequences

- One pull request can change the API and its clients together.
- Docs, decisions and contracts live in one place.
- CI must be path-aware, so each workflow runs only when its folders change.
- The repo grows over time; that is acceptable at our scale.
