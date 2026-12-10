# Security Policy

This repository is an educational portfolio project and is not intended for production use.

## Reporting a vulnerability

Please report suspected vulnerabilities privately through GitHub's **Report a vulnerability** feature on this repository when it is available. Do not publish credentials, personal data, or exploit details in a public issue.

## Scope and current limitations

- The application uses HTTP Basic authentication. Do not deploy it publicly without HTTPS and a stronger session/token design.
- Database credentials must be supplied through environment variables and must never be committed.
- Review authorization rules for every endpoint before using real user data.
- Keep dependencies updated and run tests before accepting changes.
