# 0002. Use Maven to build the Java core

- Status: Accepted
- Date: 2026-12-24

## Context

The Java core (`apps/core`) needs a build tool for dependencies, compiling,
testing, formatting checks and packaging. The two mainstream options are Maven
and Gradle. I already use Maven at work. This project's learning goals are
system design, queues, ML and cloud, not the build tool itself.

## Decision

Use Maven, with the Maven Wrapper (`mvnw`) so everyone and CI run the same
version. A parent `pom.xml` at the repo root pins shared versions.

## Alternatives considered

- Gradle (Kotlin DSL): shorter config, a build cache that skips unchanged work,
  and custom build logic written as code. Not picked because familiarity with
  Maven lets learning time go to the rest of the system.

## Consequences

- Config is more verbose XML, especially if we add more Java modules.
- No build cache by default; builds redo work. Fine at our size; the Apache
  Maven Build Cache extension can be added if builds get slow.
- Custom build steps need a plugin instead of inline code. Plugins exist for
  everything we plan to use (Spring Boot, Spotless, OpenAPI generation).
- Switching to Gradle later is possible and takes about a day.
