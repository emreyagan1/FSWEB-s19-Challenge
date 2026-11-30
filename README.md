# Twitter API — Full Stack Capstone

Spring Boot + PostgreSQL REST API and a small React frontend. Backend runs at **http://localhost:3000**, frontend at **http://localhost:3200**.

## Requirements
- Java 17+
- Maven 3.9+
- PostgreSQL 15+
- Node.js 18+ and npm

## Database
Create or use a PostgreSQL database. Default connection is:
- URL: jdbc:postgresql://localhost:5432/postgres
- Username: postgres
- Password: supplied through the DB_PASSWORD environment variable

Do not commit database passwords. Set the values in your shell before starting the backend:

```bash
export DB_URL=jdbc:postgresql://localhost:5432/postgres
export DB_USERNAME=postgres
export DB_PASSWORD='YOUR_POSTGRES_PASSWORD'
```

The schema is created/updated by Hibernate on startup (`spring.jpa.hibernate.ddl-auto=update`).

## Run backend
```bash
cd backend
mvn clean test
mvn spring-boot:run
```

## Run frontend
In a second terminal:
```bash
cd frontend
npm install
npm run dev
```
Open http://localhost:3200.

## Authentication
- `POST /register` — JSON: `{"username":"emre","email":"emre@example.com","password":"password123"}`
- `POST /login` — JSON: `{"email":"emre@example.com","password":"password123"}`
- `PUT /password` — authenticated; JSON: `{"currentPassword":"password123","newPassword":"newpassword456"}`

Passwords are stored with BCrypt. Authenticated API calls use HTTP Basic with the registered email and password. The frontend handles this automatically and updates its in-memory credentials after a successful password change. For production deployment, use HTTPS and a token-based authentication flow.

## Endpoints
All endpoints except register/login require authentication.

| Method | Endpoint | Purpose |
|---|---|---|
| POST | /tweet | Create a tweet for the authenticated user |
| GET | /tweet/findByUserId?userId={id} | List a user's tweets |
| GET | /tweet/findById?id={id} | Get tweet detail |
| PUT | /tweet/{id} | Update own tweet |
| DELETE | /tweet/{id} | Delete own tweet |
| POST | /comment | Create comment; JSON: `{"tweetId":1,"content":"Nice!"}` |
| PUT | /comment/{id} | Update own comment |
| DELETE | /comment/{id} | Delete as comment author or tweet owner |
| POST | /like | Like tweet; JSON: `{"tweetId":1}` |
| POST | /dislike | Remove current user's like; JSON: `{"tweetId":1}` |
| POST | /retweet | Retweet; JSON: `{"tweetId":1}` |
| DELETE | /retweet/{id} | Remove own retweet |

Tweet JSON: `{"content":"Hello world"}`. Comment update JSON: `{"content":"Edited comment"}`.

## Architecture
`controller → service → repository → entity`, with DTOs for API payloads, Spring Security, BCrypt, bean validation, centralized exception handling, PostgreSQL persistence and service unit tests.

## CORS
Spring Security CORS configuration allows the React origin `http://localhost:3200` and the required methods/headers.

## Frontend
The React app supports registration, login, changing the current user's password, creating a tweet, listing the authenticated user's tweets, refreshing the list and deleting one's own tweets.
