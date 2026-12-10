# Chirp — Social Posting App (Full-Stack Capstone)

A learning project that pairs a React client with a Spring Boot REST API and PostgreSQL persistence. It demonstrates account registration/login, authenticated tweet creation, listing and deletion, and password changes.

## Tech stack

- **Frontend:** React 18, Vite
- **Backend:** Java 17, Spring Boot 3, Spring Web, Spring Data JPA, Spring Security, Bean Validation
- **Database:** PostgreSQL
- **Build:** Maven, npm

## Features implemented

- User registration and login
- Password hashing with BCrypt
- Authenticated tweet creation and retrieval
- Tweet deletion by its owner
- Password change flow
- API endpoints for tweets, comments, likes, dislikes, and retweets
- Frontend screens for authentication and a basic personal feed

The README documents the broader API surface; verify each endpoint and its authorization rules before treating every endpoint as production-ready.

## Run locally

### Backend

Requirements: Java 17+, Maven, PostgreSQL.

Configure the database through environment variables. Example:

```bash
export DB_URL='jdbc:postgresql://localhost:5432/postgres'
export DB_USERNAME='postgres'
export DB_PASSWORD='your-local-password'
cd backend
mvn clean test
mvn spring-boot:run
```

The backend listens on port `3000`.

### Frontend

In a second terminal:

```bash
cd frontend
npm install
npm run dev
```

The Vite development server is configured for port `3200`.

## Security notes and limitations

- Never commit real database passwords, tokens, or production credentials. Use environment variables or a local untracked configuration file.
- The frontend currently sends HTTP Basic credentials to the API. Use HTTPS and replace this with a safer token/session approach before any public production deployment.
- Configure CORS, database permissions, password policy, rate limiting, and error handling for the target environment.
- The default database URL points to a local development database; do not expose a production database publicly.
- This is an educational portfolio project, not a production-hardened social network.

## Architecture

The backend follows a controller/service/repository/entity structure with DTOs, Spring Security, BCrypt, validation, and PostgreSQL persistence.

## Next improvements

- Add integration tests for authentication and all protected endpoints.
- Review authorization checks for every read/write operation.
- Replace HTTP Basic with a token-based authentication flow.
- Add API documentation and deployment instructions.
- Add screenshots and a short demo after verifying the app locally.
