# Contributing to Zepot

Thank you for your interest in contributing to Zepot! This document explains how to get started, what we expect from contributions, and the legal requirements.

## Contributor License Agreement (CLA)

**All contributors must sign the CLA before their pull request can be merged.**

We use [CLA Assistant](https://cla-assistant.io/) to manage signatures. When you open your first pull request, the CLA Assistant bot will post a comment with a link to sign the agreement. The process is fully automated — you only need to sign once.

> **No CLA signature = no merge.** The bot will block merging until the CLA is signed by all commit authors in the PR.

<details>
<summary><strong>Read the full CLA text</strong></summary>

### Zepot Individual Contributor License Agreement

_Based on the Apache Individual Contributor License Agreement v2.0_

Thank you for your interest in contributing to Zepot, owned by Simon Varivoda
(the "Project Owner"). In order to clarify the intellectual property license
granted with Contributions from any person or entity, the Project Owner requires
a Contributor License Agreement ("CLA") on file that has been signed by each
Contributor, indicating agreement to the license terms below. This license is
for your protection as a Contributor as well as the protection of the Project
Owner and the project's users; it does not change your rights to use your own
Contributions for any other purpose.

**You accept and agree to the following terms and conditions for your present and
future Contributions submitted to the Project. Except for the license granted
herein to the Project Owner and recipients of software distributed by the
Project Owner, you reserve all right, title, and interest in and to your
Contributions.**

#### 1. Definitions

"You" (or "Your") shall mean the copyright owner or legal entity authorized by
the copyright owner that is making this Agreement. For legal entities, the
entity making a Contribution and all other entities that control, are controlled
by, or are under common control with that entity are considered to be a single
Contributor.

"Contribution" shall mean any original work of authorship, including any
modifications or additions to an existing work, that is intentionally submitted
by You to the Project for inclusion in, or documentation of, the Project. For
the purposes of this definition, "submitted" means any form of electronic,
verbal, or written communication sent to the Project Owner or its
representatives, including but not limited to communication on electronic mailing
lists, source code control systems, and issue tracking systems that are managed
by, or on behalf of, the Project for the purpose of discussing and improving the
Project, but excluding communication that is conspicuously marked or otherwise
designated in writing by You as "Not a Contribution."

#### 2. Grant of Copyright License

Subject to the terms and conditions of this Agreement, You hereby grant to the
Project Owner and to recipients of software distributed by the Project Owner a
perpetual, worldwide, non-exclusive, no-charge, royalty-free, irrevocable
copyright license to reproduce, prepare derivative works of, publicly display,
publicly perform, sublicense, and distribute Your Contributions and such
derivative works.

#### 3. Grant of Patent License

Subject to the terms and conditions of this Agreement, You hereby grant to the
Project Owner and to recipients of software distributed by the Project Owner a
perpetual, worldwide, non-exclusive, no-charge, royalty-free, irrevocable patent
license to make, have made, use, offer to sell, sell, import, and otherwise
transfer the Contribution, where such license applies only to those patent claims
licensable by You that are necessarily infringed by Your Contribution(s) alone or
by combination of Your Contribution(s) with the Project to which such
Contribution(s) was submitted.

#### 4. Representations

You represent that you are legally entitled to grant the above licenses. If your
employer(s) has rights to intellectual property that you create that includes your
Contributions, you represent that you have received permission to make
Contributions on behalf of that employer, that your employer has waived such
rights for your Contributions, or that your employer has executed a separate
Corporate CLA.

You represent that each of Your Contributions is Your original creation. You
represent that Your Contribution submissions include complete details of any
third-party license or other restriction (including, but not limited to, related
patents and trademarks) of which you are personally aware and which are
associated with any part of Your Contributions.

#### 5. Support; Warranty Disclaimer

You are not expected to provide support for Your Contributions, except to the
extent You desire to provide support. You may provide support for free, for a
fee, or not at all. Unless required by applicable law or agreed to in writing,
You provide Your Contributions on an "AS IS" BASIS, WITHOUT WARRANTIES OR
CONDITIONS OF ANY KIND, either express or implied, including, without limitation,
any warranties or conditions of TITLE, NON-INFRINGEMENT, MERCHANTABILITY, or
FITNESS FOR A PARTICULAR PURPOSE.

#### 6. No Copyright Assignment

For the avoidance of doubt, this Agreement is a **license grant only**. You
retain all right, title, and interest in the copyright of Your Contributions.
This Agreement does not transfer or assign any copyright or other intellectual
property rights from You to the Project Owner.

</details>

## Getting Started

### Prerequisites

- **JDK 17+** (a compatible toolchain is resolved automatically via Gradle)
- **Android SDK** (if you plan to work on the Android target)
- **Git**

### Clone and Build

```shell
git clone https://github.com/simonvar/zepot.git
cd zepot
./gradlew build
```

### Project Structure

| Module | Description |
|---|---|
| `core:model` | Shared data models |
| `core:api-client` | API client |
| `core:domain` | Business logic |
| `core:ui` | Shared Compose UI components |
| `core:apk-parser` | APK parsing utilities |
| `server` | Ktor server application |
| `web` | Web (Wasm/JS) frontend |
| `android` | Android application |
| `desktop` | Desktop (JVM) application |
| `cli` | Command-line interface |

### Running Targets

```shell
# Server
./gradlew :server:run

# Desktop
./gradlew :desktop:run

# Android (build APK)
./gradlew :android:assembleDebug

# Web (Wasm)
./gradlew :web:wasmJsBrowserDevelopmentRun
```

## Code Style

This project uses [ktlint](https://pinterest.github.io/ktlint/) with [Compose rules](https://mrmans0n.github.io/compose-rules/) for automated code style enforcement.

- Follow the [Kotlin coding conventions](https://kotlinlang.org/docs/coding-conventions.html).
- Keep public API surface minimal — prefer `internal` visibility unless the symbol must be exposed.
- Write self-documenting code; avoid redundant comments.

```shell
# Check code style
./gradlew ktlintCheck

# Auto-format code
./gradlew ktlintFormat

# Install pre-commit hook (one-time setup)
./gradlew addKtlintCheckGitPreCommitHook
```

## Pull Request Process

1. **Fork** the repository and create a feature branch from `main`.
2. Make your changes in small, focused commits.
3. Make sure the project builds successfully:
   ```shell
   ./gradlew build
   ```
4. Open a pull request against `main`.
5. **Sign the CLA** when prompted by the CLA Assistant bot.
6. Address review feedback. Maintainers may request changes before merging.

### PR Guidelines

- Keep PRs focused on a single change. Split unrelated changes into separate PRs.
- Provide a clear description of *what* and *why*.
- Reference related issues (e.g., `Closes #42`) when applicable.
- Ensure no unrelated formatting or whitespace changes are included.

## Reporting Issues

Use [GitHub Issues](../../issues) to report bugs or request features. Please include:

- Steps to reproduce (for bugs).
- Expected vs. actual behavior.
- Environment details (OS, JDK version, target platform).

## License

By contributing to Zepot, you agree that your contributions will be licensed under the project's [FSL-1.1-ALv2 license](LICENSE.md), and you grant the licenses described in the CLA above.
