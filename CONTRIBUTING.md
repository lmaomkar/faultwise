# Contributing to faultwise

Thanks for helping! This file explains how we work.

## Workflow

1. Create a short-lived branch from `main`: `feat/<topic>`, `fix/<topic>` or `chore/<topic>`.
2. Make small commits that each do one thing.
3. Open a pull request. CI must be green before merging.
4. Pull requests are squash-merged, so `main` gets one clean commit per PR.

`main` must always build and pass its tests.

## Commit messages

We follow [Conventional Commits](https://www.conventionalcommits.org):

```
<type>(<optional scope>): <short summary>
```

Types: `feat` (new feature), `fix` (bug fix), `docs`, `test`, `refactor`,
`perf`, `chore` (maintenance), `ci`, `build`.
Scopes: `core`, `ml`, `agent`, `edge`, `dashboard`, `sdk-js`, `sdk-python`, `infra`.

Example: `feat(core): accept events on the ingest endpoint`

## Code style

Formatters decide the style, so we never argue about it. CI fails on unformatted code.

| Part | Formatter and linter | Tests |
| --- | --- | --- |
| Java (`apps/core`) | Spotless with google-java-format | JUnit 5, Testcontainers |
| Python (`apps/ml`, `apps/agent`) | Ruff, mypy | pytest |
| TypeScript (`apps/dashboard`, `sdks/js`) | Biome | Vitest |

## Design rules

- Package by feature, not by layer. Modules talk only through public APIs or events.
- External technology (queue, database, LLM, email) sits behind an interface.
- Configuration comes from environment variables. List every new one in `.env.example`.
- Never commit secrets. Database changes go through Flyway migrations only.
- Logs are structured JSON with no personal data.

## Decisions

Any decision that is hard to reverse gets a short ADR in `docs/adr/`.
Copy `docs/adr/0000-template.md` and give it the next number.

## Definition of done

A change is done when it has tests, the docs (or an ADR) are updated, and CI is green.
