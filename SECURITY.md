# Security Policy

## Reporting a Vulnerability

**Please do NOT report security vulnerabilities through public GitHub issues.**

Instead, report them via **GitHub Private Vulnerability Reporting**:

1. Go to the [Security Advisories](https://github.com/simonvar/zepot/security/advisories) page.
2. Click **"Report a vulnerability"**.
3. Fill in the details and submit.

Alternatively, you can email **simonvar@protonmail.com** with the details.

### What to Include

- Description of the vulnerability and its potential impact.
- Steps to reproduce or a proof of concept.
- Affected component(s) and version(s).
- Any suggested fix, if you have one.

## Response Timeline

| Step | Timeframe |
|---|---|
| Acknowledgement of your report | 48 hours |
| Initial assessment and severity triage | 7 days |
| Fix development and release | depends on severity |

Critical and high-severity issues will be prioritized. You will be kept informed of progress.

## Scope

The following are in scope:

- `server` — the Ktor server application
- `web` — the web frontend (XSS, CSRF, etc.)
- `android`, `desktop` — client applications
- `cli` — command-line tool
- Build and supply chain integrity (dependencies, CI pipelines)

The following are **out of scope**:

- Vulnerabilities in third-party dependencies that are already publicly disclosed (please open a regular issue instead).
- Denial of service through resource exhaustion on self-hosted instances.
- Social engineering attacks.

## Disclosure Policy

- We follow **coordinated disclosure**. Please allow us a reasonable timeframe to address the issue before any public disclosure.
- Once a fix is released, we will publish a security advisory on GitHub crediting the reporter (unless anonymity is requested).

## Safe Harbor

We will not pursue legal action against anyone who reports a vulnerability in good faith and follows this policy.
