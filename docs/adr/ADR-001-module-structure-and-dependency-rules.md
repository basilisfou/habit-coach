# 1. Module structure and dependency rules

Date: 2026-12-08
Status: Accepted

## Context
One KMP repo for Android and iOS. Most of the app is a normal tracker;
AI is one bounded layer. Boundaries must be enforced by the build and
by tests, not by discipline.

## Decision
Modules now: :core:domain, :core:data, :ai:contract, :feature:today, composeApp.
Added when their phase starts: :core:health (P1), :ai:remote, :ai:evals, backend/ (P2).

Allowed dependencies (everything else is forbidden):

| Module         | May depend on                          |
|----------------|----------------------------------------|
| :core:domain   | nothing (kotlinx-datetime only)        |
| :ai:contract   | :core:domain                           |
| :core:data     | :core:domain                           |
| :feature:*     | :core:domain, :ai:contract             |
| composeApp     | everything (wiring and navigation only)|

- Repository interfaces live in :core:domain; :core:data implements them.
- Features never depend on :core:data, on other features, or on any AI implementation.
- :core:domain has no Compose, Android, iOS or AI imports.
- Only composeApp binds implementations to interfaces (Koin).

## Consequences
+ Domain logic is pure Kotlin and fast to unit test.
+ Swapping storage or the AI provider touches one module.
- More modules and Gradle setup; mitigated by convention plugins.
- Rules are checked by Konsist tests (ADR is the spec, tests are the guard).
