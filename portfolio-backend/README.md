# Portfolio Backend (Spring Boot)

## Run it
```bash
mvn spring-boot:run
```
API comes up at http://localhost:8080

Endpoints:
- GET  /api/skills
- GET  /api/projects
- POST /api/contact   body: { "name": "...", "email": "...", "message": "..." }

H2 console (view the actual data): http://localhost:8080/h2-console
  JDBC URL: jdbc:h2:mem:portfoliodb, user: sa, no password
