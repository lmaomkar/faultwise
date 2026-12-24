# 0003. Build the core as a modular monolith

- Status: Accepted
- Date: 2026-12-24

## Context

The core has several jobs: accept events (ingest), process them from a queue
(workers), group them into issues, serve the dashboard's REST API, manage
accounts and send alerts. These could be separate services from day one,
but the team is one person and traffic is zero.

## Decision

Build one Spring Boot application split into feature modules: `ingest`,
`grouping`, `issues`, `accounts`, `alerting`, plus `shared`. Spring Modulith
checks the borders in a test: a module may use another only through its public
API or events, never its internal classes. The same jar can later run in an
`api` role or a `worker` role, chosen by a Spring profile.

## Alternatives considered

- Microservices from the start: independent deploys and scaling, but every
  module call becomes a network call, debugging spans several processes, and
  each service needs its own pipeline. Too much cost before there is a reason.
- A plain monolith with no enforced modules: simplest, but borders erode and
  a later split becomes a rewrite.

## Consequences

- One deployable, one database, simple local development and debugging.
- Module borders are enforced by a failing test, not by discipline alone.
- Splitting later is a clean cut: start with separate api and worker
  processes, then extract a module into its own service if needed.
- All modules scale together until we split them.
