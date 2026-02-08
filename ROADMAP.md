# Roadmap

Infrastructure and tooling tasks to complete before active development.

## Code Quality

- [ ] **Add ktlint** — Kotlin linter/formatter. Integrate via Gradle plugin, add `.editorconfig` with project rules, add `lintKotlin` / `formatKotlin` tasks.
- [ ] **Add detekt** — static analysis for code smells and complexity. Configure `detekt.yml` with project-specific rules, integrate into build pipeline.
- [ ] **Add JUnit 5** — testing framework. Configure `useJUnitPlatform()` across modules, set up multiplatform test source sets.
- [ ] **Add Konsist** — architectural linting for Kotlin. Define structural rules (packaging, naming, dependency direction between modules).

## CI/CD

- [ ] **Set up CI pipelines** — GitHub Actions workflows: build on PR, run tests, ktlint/detekt checks, CLA verification.
- [ ] **Set up Dependabot** — automated dependency updates for Gradle dependencies and GitHub Actions.

## Security

- [ ] **Set up commit signing** — enforce GPG/SSH signed commits, document setup for contributors, configure branch protection to require verified signatures.

## Automation

- [ ] **Set up agent** — configure automated agent for routine tasks.
