# 0004. License the project under Apache-2.0

- Status: Accepted
- Date: 2026-12-24

## Context

faultwise is public and meant to be used, forked and contributed to.
Without a license, the code is "all rights reserved" and nobody can legally
use it. A hosted paid plan may come later.

## Decision

Use the Apache License 2.0. Keep the official text unchanged in `LICENSE`,
and the copyright owner in `NOTICE`.

## Alternatives considered

- MIT: equally permissive and shorter, but has no explicit patent grant.
- AGPL-3.0: forces anyone hosting a modified copy to publish their changes,
  which protects a hosted plan, but many companies avoid AGPL code.

## Consequences

- Anyone can use, modify and sell work based on faultwise, keeping our notices.
- The explicit patent grant makes companies comfortable adopting it.
- Others could host faultwise commercially; we accept that for adoption.
- Code already released stays Apache-2.0 forever. Relicensing future versions
  would need permission from every contributor, so decide on a CLA or DCO
  before accepting the first outside contribution.
