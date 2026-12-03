# Contributing Guide

## Branch Strategy

- **Production:** `main`
- **Integration / Development:** `develop`

Always branch feature and fix work off `develop` (for example, `feature/backend/hotel-search` or `fix/frontend/chat-ui`).

## Development Principles

- Work in small, focused increments.
- Run the relevant test suites after each change.
- Make atomic commits with clear commit messages.
- Write concise pull request descriptions explaining the change and how it was verified.
- Verify backend and frontend builds/tests pass before opening a pull request.

## Pull Request Rules

- Target `develop` for `feature/*` and `fix/*` branches (`develop` is merged into `main` only for releases).
- Request reviews from teammates before merging.
- Require at least one approval and a green GitHub Actions CI run (`./mvnw -f backend/pom.xml test` and `cd frontend && npm test`) prior to merge.

## Coding Standards

- **Backend:** Maintain strict module boundaries, input validation, and structured error handling.
- **Frontend:** Keep UI components modular and isolate HTTP calls inside the API client layer.
- **Security:** Never commit API keys, secrets, or `.env` files to the repository.
